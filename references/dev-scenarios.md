# 开发场景完整示例

> 本文件从 SKILL.md 拆出，包含各类开发场景的完整代码示例。需要时由 SKILL.md 引用加载。

## 7.1 校验类 Action 开发要点

1. 通过 `requestId` 关联 `workflow_requestbase`（当前流程）
2. 明细数据从 `formtable_main_{formid}` 和 `formtable_main_{formid}_dt{N}` 读取
3. 排除当前流程：`WHERE requestid != ?`
4. 排除已完成流程：`WHERE currentnodetype != 0`（0=已归档）
5. 白名单跳过：先查白名单表，命中则 continue
6. 返回 `code=0` 阻止提交，`msg` 写明原因

```java
// 完整示例：校验字段值重复
public Map execute(Map<String, Object> params) {
    Map<String, String> ret = new HashMap<>();
    ret.put("code", "1");
    try {
        String requestId = Util.null2String(params.get("requestId"));
        String fieldName = Util.null2String(params.get("fieldName")); // 要校验的字段名
        String tableName = Util.null2String(params.get("tableName")); // 表单表名
        RecordSet rs = new RecordSet();

        // 1. 查当前流程的字段值
        rs.executeQuery("SELECT " + fieldName + " FROM " + tableName + " WHERE requestid = ?", requestId);
        if (!rs.next()) { ret.put("msg", "未找到当前流程数据"); return ret; }
        String fieldValue = rs.getString(fieldName);

        // 2. 查白名单
        rs.executeQuery("SELECT 1 FROM uf_skipcheck WHERE field_value = ?", fieldValue);
        if (rs.next()) { ret.put("msg", "白名单跳过"); return ret; }

        // 3. 查重复（排除当前流程、排除已归档）
        rs.executeQuery(
            "SELECT COUNT(*) AS cnt FROM " + tableName + " t " +
            " JOIN workflow_requestbase wr ON t.requestid = wr.requestid " +
            " WHERE t." + fieldName + " = ? AND t.requestid != ? AND wr.currentnodetype != 0",
            fieldValue, requestId);
        if (rs.next() && rs.getInt("cnt") > 0) {
            ret.put("code", "0");
            ret.put("msg", "该值已存在，请勿重复提交");
        }
    } catch (Exception e) {
        log.error("CheckRepeatAction error", e);
        ret.put("code", "0");
        ret.put("msg", "系统异常：" + e.getMessage());
    }
    return ret;
}
```

## 7.2 ESB 传参格式

参数通过 `Map<String, Object> params` 传入：
- 简单值：`params.get("key")` → String
- JSON 对象：`params.get("key")` → JSON 字符串，需 `JSON.parseObject()` 解析
- JSON 数组：`params.get("key")` → JSON 字符串，需 `JSON.parseArray()` 解析

```java
// 完整示例：接收JSON参数并解析
public Map execute(Map<String, Object> params) {
    Map<String, String> ret = new HashMap<>();
    ret.put("code", "1");
    try {
        // 简单参数
        String requestId = Util.null2String(params.get("requestId"));
        String billids = Util.null2String(params.get("billids"));

        // JSON对象参数
        String configStr = Util.null2String(params.get("config"));
        if (!configStr.isEmpty()) {
            JSONObject config = JSON.parseObject(configStr);
            String apiUrl = config.getString("apiUrl");
            String token = config.getString("token");
        }

        // JSON数组参数
        String itemsStr = Util.null2String(params.get("items"));
        if (!itemsStr.isEmpty()) {
            JSONArray items = JSON.parseArray(itemsStr);
            for (int i = 0; i < items.size(); i++) {
                JSONObject item = items.getJSONObject(i);
                String name = item.getString("name");
                String value = item.getString("value");
            }
        }

        ret.put("msg", "参数解析成功");
    } catch (Exception e) {
        ret.put("code", "0");
        ret.put("msg", e.getMessage());
    }
    return ret;
}
```

## 7.3 流程提交后写入建模表

```
流程提交 → Action 获取 requestId →
  查表单数据 →
  建模表三件套写入 →
  返回结果
```

```java
// 完整示例：流程归档后写入建模表
public Map execute(Map<String, Object> params) {
    Map<String, String> ret = new HashMap<>();
    ret.put("code", "1");
    try {
        String requestId = Util.null2String(params.get("requestId"));
        RecordSet rs = new RecordSet();

        // 1. 查流程表单数据
        rs.executeQuery("SELECT * FROM formtable_main_799 WHERE requestid = ?", requestId);
        if (!rs.next()) { ret.put("code", "0"); ret.put("msg", "未找到表单数据"); return ret; }
        String field1 = rs.getString("field1");
        String field2 = rs.getString("field2");

        // 2. 建模表写入三件套
        String tableName = "uf_target_table";
        int modeId = 0, formId = 0;
        RecordSet rsMode = new RecordSet("CommonConstant.DB_INNER_SYS");
        rsMode.executeQuery("SELECT id, formid FROM modeinfo WHERE tablename = ?", tableName);
        if (rsMode.next()) { modeId = rsMode.getInt("id"); formId = rsMode.getInt("formid"); }

        String todayDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String todayTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        ModeDataIdUpdate mode = new ModeDataIdUpdate();
        int newId = mode.getModeDataNewId(tableName, modeId, 1, 0, todayDate, todayTime);

        // 3. UPDATE 业务字段 + 修改信息（合并）
        rs.executeUpdate(
            "UPDATE " + tableName + " SET field1=?, field2=?, modedatamodifier=?, modedatamodifydatetime=? WHERE id=?",
            field1, field2, "1", todayDate + " " + todayTime, newId);

        // 4. 权限设置
        ModeRightInfo mri = new ModeRightInfo();
        mri.editModeDataShare(1, modeId, newId);

        ret.put("id", String.valueOf(newId));
        ret.put("msg", "写入成功");
    } catch (Exception e) {
        ret.put("code", "0");
        ret.put("msg", e.getMessage());
    }
    return ret;
}
```

## 7.4 定时同步数据

```
Job.execute() →
  查源系统数据（HTTP/数据库）→
  对比目标表 →
  增量 INSERT/UPDATE →
  记录日志
```

```java
// 完整示例：定时从外部API拉取数据写入建模表
public Map execute(Map<String, Object> params) {
    Map<String, String> ret = new HashMap<>();
    ret.put("code", "1");
    try {
        String apiUrl = Util.null2String(params.get("apiUrl"));
        String token = Util.null2String(params.get("token"));
        String tableName = Util.null2String(params.get("tableName"));
        RecordSet rs = new RecordSet();

        // 1. 调用外部API获取数据
        URL url = new URL(apiUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestProperty("Authorization", "Bearer " + token);
        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) sb.append(line);
        br.close();

        JSONArray dataList = JSON.parseArray(sb.toString());
        int insertCount = 0, updateCount = 0;

        // 2. 增量同步
        for (int i = 0; i < dataList.size(); i++) {
            JSONObject item = dataList.getJSONObject(i);
            String extId = item.getString("id");
            String name = item.getString("name");

            // 查是否已存在
            rs.executeQuery("SELECT id FROM " + tableName + " WHERE ext_id = ?", extId);
            if (rs.next()) {
                int existId = rs.getInt("id");
                // UPDATE 业务字段 + 修改信息（合并）
                rs.executeUpdate(
                    "UPDATE " + tableName + " SET name=?, modedatamodifier=?, modedatamodifydatetime=? WHERE id=?",
                    name, "1", todayDate + " " + todayTime, existId);
                updateCount++;
            } else {
                // INSERT（三件套）
                // ... getModeDataNewId → UPDATE → editModeDataShare
                insertCount++;
            }
        }
        log.info("SyncJob done: insert=" + insertCount + ", update=" + updateCount);
        ret.put("msg", "同步完成：新增" + insertCount + "条，更新" + updateCount + "条");
    } catch (Exception e) {
        ret.put("code", "0");
        ret.put("msg", e.getMessage());
    }
    return ret;
}
```

## 7.5 外部系统 API 对接

```
Action.execute() →
  1. 获取/刷新 token →
  2. 构建请求（签名/加密）→
  3. 发送 HTTP 请求 →
  4. 解析响应（解密/解压）→
  5. 可选：写入建模表
```

```java
// 完整示例：外部API对接（token刷新+签名+请求+解析）
public Map execute(Map<String, Object> params) {
    Map<String, String> ret = new HashMap<>();
    ret.put("code", "1");
    try {
        String baseUrl = Util.null2String(params.get("baseUrl"));
        String apiKey = Util.null2String(params.get("apiKey"));
        String apiSecret = Util.null2String(params.get("apiSecret"));

        // 1. 获取/刷新 token（缓存到建模表或静态变量）
        String token = refreshToken(baseUrl, apiKey, apiSecret);

        // 2. 构建签名
        String timestamp = String.valueOf(System.currentTimeMillis());
        String sign = md5(apiKey + timestamp + apiSecret);

        // 3. 发送请求
        JSONObject reqBody = new JSONObject();
        reqBody.put("action", "query");
        reqBody.put("timestamp", timestamp);
        reqBody.put("sign", sign);

        HttpURLConnection conn = (HttpURLConnection) new URL(baseUrl + "/api/data").openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setRequestProperty("Authorization", "Bearer " + token);
        conn.getOutputStream().write(reqBody.toJSONString().getBytes("UTF-8"));

        // 4. 解析响应
        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) sb.append(line);
        JSONObject resp = JSON.parseObject(sb.toString());

        if ("200".equals(resp.getString("code"))) {
            ret.put("data", resp.getString("data"));
        } else {
            ret.put("code", "0");
            ret.put("msg", "API返回错误：" + resp.getString("message"));
        }
    } catch (Exception e) {
        ret.put("code", "0");
        ret.put("msg", e.getMessage());
    }
    return ret;
}
```

## 7.6 邮件发送完整流程

```
Action.execute() →
  1. 根据 billids 查业务数据（收件人、标题、内容、附件）→
  2. 收件人可从表字段直接取 / 通过部门矩阵查上级邮箱 →
  3. 构建邮件（标题 + 正文 + 附件）→
  4. 调用邮件工具发送 →
  5. 回写发送状态和时间
```

**附件处理**（配合 FileHandler 使用）：
```java
// FileHandler 读取 OA 附件 docId → 文件流
FileHandler fh = new FileHandler();
Map<String, byte[]> fileMap = fh.unzipFile2Stream(docId);  // key=文件名, value=文件内容

ArrayList filenames = new ArrayList();
ArrayList filecontents = new ArrayList();
for (Map.Entry<String, byte[]> entry : fileMap.entrySet()) {
    filenames.add(entry.getKey());
    filecontents.add(new ByteArrayInputStream(entry.getValue()));
}

// EmailHandler 发送邮件（含附件）
EmailHandler handler = new EmailHandler();
boolean ok = handler.emailCommonRemind(
    "a@test.com,b@test.com",  // 收件人，逗号分隔
    "cc@test.com",             // 抄送人（可为空串）
    "",                        // 密送人（可为空串）
    "邮件主题",
    "<h1>HTML正文</h1>",
    filenames,                 // ArrayList 附件文件名列表
    filecontents               // ArrayList 附件内容（InputStream）列表
);
```

> **注意**：`EmailHandler` 和 `FileHandler` 为项目自定义工具类，源码在 `references/common-utils/` 下，使用前需复制到项目中。无附件需求时可用 E9 内置 `SendEmail`。