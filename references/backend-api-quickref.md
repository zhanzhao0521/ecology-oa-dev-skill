# 后端 API 速查

> 泛微 Ecology E9 后端开发常用 API、工具类和代码片段。需要时由 SKILL.md 引用加载。

---

## 一、核心工具类

| 类 | 用途 | 常用方法 | 来源 |
|----|------|----------|------|
| `weaver.conn.RecordSet` | 数据库操作 | `executeQuery()`, `executeUpdate()` | E9 内置 |
| `weaver.general.Util` | 类型转换 | `null2String()`, `null2Int()`, `getIntValue()` | E9 内置 |
| `ModeDataIdUpdate` | 建模表生成 ID | `getModeDataNewId(tableName, modeId, creatorType, 0, date, time)` | E9 内置 |
| `ModeRightInfo` | 建模权限设置 | `editModeDataShare(1, modeId, dataId)` | E9 内置 |
| `CodeBuilder` | 建模编号生成 | `getCodeBuilderRule()` | E9 内置 |
| `ResourceComInfo` | 人员信息 | `getLastnames(id)`, `getDepartmentID(id)`, `getEmail(id)` | E9 内置 |
| `EmailHandler` | 发送邮件（含附件、抄密送、日志） | `emailCommonRemind(sendTo, sendCc, sendBcc, subject, content, filenames, filecontents)` | **项目自定义** → `common-utils/EmailHandler.java` |
| `FileHandler` | OA 附件读取/解压 | `unzipFile2Stream(fileId)` → Map(filenames, filecontents) | **项目自定义** → `common-utils/FileHandler.java` |
| `cn.hutool.http.HttpRequest` | HTTP 请求 | `get()`, `post()`, `body()`, `execute()` | **第三方库（Hutool）** |

---

## 二、建模表写入三件套（必须按顺序）

```java
// 1. 生成新 ID（内部自动 INSERT 含系统字段的空记录）
ModeDataIdUpdate mode = new ModeDataIdUpdate();
int newId = mode.getModeDataNewId(tableName, modeId, 1, 0, todayDate, todayTime);

// 2. UPDATE 业务字段 + 修改信息（合并为一条SQL）
rs.executeUpdate(
    "UPDATE " + tableName + " SET field1=?, modedatamodifier=?, modedatamodifydatetime=? WHERE id=?",
    v1, userId, todayDate + " " + todayTime, newId);

// 3. 权限设置
ModeRightInfo modeRight = new ModeRightInfo();
modeRight.editModeDataShare(1, modeId, newId);
```

> **关键**：`getModeDataNewId()` 内部已完成 INSERT（含 modedatacreater 等系统字段），不需要手动再 INSERT。建模表 UPDATE 时**必须**同步带上 `modedatamodifier` 和 `modedatamodifydatetime`，否则列表页修改时间不会更新。

---

## 三、获取 modeId 和 formId

```java
RecordSet rs = new RecordSet("CommonConstant.DB_INNER_SYS");
rs.executeQuery("SELECT id, formid FROM modeinfo WHERE tablename = ?", tableName);
if (rs.next()) { modeId = rs.getInt("id"); formId = rs.getInt("formid"); }
```

---

## 四、HTTP 请求（Hutool）

```java
// GET
HttpResponse resp = HttpRequest.get(url).header("Authorization", "Bearer " + token).execute();
// POST JSON
HttpResponse resp = HttpRequest.post(url).header("Content-Type", "application/json")
    .body(jsonStr).execute();
```

> 无 Hutool 时可用 `HttpURLConnection` 替代，见 `action-templates.md` 中的外部对接模板。

---

## 五、JSON 处理（FastJSON）

```java
JSONObject json = JSON.parseObject(str);
JSONArray arr = JSON.parseArray(str);
String val = json.getString("key");
```

---

## 六、流程操作常用 SQL

```sql
-- 通过 requestId 获取 workflowId
SELECT workflowid FROM workflow_requestbase WHERE requestid = ?
-- 判断流程是否归档（currentnodetype: 0=创建, 1=批准, 2=提交, 3=归档）
SELECT currentnodetype FROM workflow_requestbase WHERE requestid = ?
-- 通过表名获取 modeId 和 formId（内部数据源）
SELECT id, formid FROM modeinfo WHERE tablename = ?
```

---

## 七、数据源说明

- `RecordSet` 默认使用 `weaver` 数据源（OA 主库）
- 内部数据源用 `new RecordSet("CommonConstant.DB_INNER_SYS")`
- 事务操作用 `RecordSetTrans`
