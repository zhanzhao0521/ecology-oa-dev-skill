# Action / Job 开发模板

> 本文件从 SKILL.md 拆出，包含所有 Action 和 Job 的完整代码模板。需要时由 SKILL.md 引用加载。

## 一、Action 开发模板

### 1.1 统一入口规范

所有 Action 均无基类约束，统一入口：

```java
package com.yourcompany.esb.action;

import java.util.*;
import org.apache.log4j.Logger;
import weaver.general.Util;
import weaver.conn.RecordSet;

public class XxxAction {
    private Logger log = Logger.getLogger(XxxAction.class);

    public Map execute(Map<String, Object> params) {
        Map<String, String> ret = new HashMap<>();
        ret.put("code", "1");  // 1=成功, 0=失败

        try {
            // 从 params 取值（ESB 传入的参数）
            String param1 = Util.null2String(params.get("param1"));
            String requestId = Util.null2String(params.get("requestId"));

            // 业务逻辑...

            ret.put("msg", "操作成功");
        } catch (Exception e) {
            log.error("XxxAction error", e);
            ret.put("code", "0");
            ret.put("msg", e.getMessage());
        }
        return ret;
    }
}
```

### 1.2 校验类 Action 模板（Check 系列）

阻止流程提交时返回 `code=0`：

```java
package com.yourcompany.esb.action;

import java.util.*;
import org.apache.log4j.Logger;
import weaver.general.Util;
import weaver.conn.RecordSet;

/**
 * 校验 XXX 是否重复/合规
 * 后台配置参数：key1={字段值} key2={字段值}
 * 返回：code=1 通过, code=0 阻止（msg 说明原因）
 */
public class CheckXxxAction {
    private Logger log = Logger.getLogger(CheckXxxAction.class);

    public Map execute(Map<String, Object> params) {
        Map<String, String> ret = new HashMap<>();
        ret.put("code", "1");

        try {
            String requestId = Util.null2String(params.get("requestId"));
            // 从 params 获取后台配置的参数

            RecordSet rs = new RecordSet();

            // 1. 查当前流程数据
            // 2. 校验逻辑
            // 3. 不通过时：
            //    ret.put("code", "0");
            //    ret.put("msg", "具体原因");

        } catch (Exception e) {
            log.error("CheckXxxAction error", e);
            ret.put("code", "0");
            ret.put("msg", "系统异常：" + e.getMessage());
        }
        return ret;
    }
}
```

**校验类常见场景：**
- 字段值重复校验（排除当前流程、排除已归档）
- 明细行重复校验
- 手机/邮箱格式校验
- 白名单跳过逻辑

### 1.3 邮件发送类 Action 模板

```java
package com.yourcompany.esb.action;

import java.util.*;
import org.apache.log4j.Logger;
import weaver.general.Util;
import weaver.conn.RecordSet;
import weaver.common.SendEmail;  // E9 内置简单邮件；复杂需求用自定义 EmailHandler（源码见 references/common-utils/EmailHandler.java）

public class SendXxxEmailAction {
    private Logger log = Logger.getLogger(SendXxxEmailAction.class);

    public Map execute(Map<String, Object> params) {
        Map<String, String> ret = new HashMap<>();
        ret.put("code", "1");

        try {
            String billids = Util.null2String(params.get("billids"));
            RecordSet rs = new RecordSet();

            // 1. 根据 billids 查表获取收件人、标题、内容、附件
            // 2. 构建邮件
            // 3. 发送
            // 4. 回写发送状态和时间

        } catch (Exception e) {
            log.error("SendXxxEmailAction error", e);
            ret.put("code", "0");
            ret.put("msg", e.getMessage());
        }
        return ret;
    }
}
```

**邮件类常见场景：**
- 流程节点触发后发送通知邮件
- 根据部门矩阵查上级邮箱推送
- 含附件的邮件发送（回写发送状态和时间）

### 1.4 通用建模表导入 Action

**核心模板**，表名/字段从参数传入，支持主表+多明细表：

```java
package com.yourcompany.esb.action;

import java.util.*;
import org.apache.log4j.Logger;
import weaver.general.Util;
import weaver.conn.RecordSet;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import weaver.formmode.setup.ModeRightInfo;
import weaver.formmode.data.ModeDataIdUpdate;

public class InsertModeDataAction {
    private Logger log = Logger.getLogger(InsertModeDataAction.class);

    public Map execute(Map<String, Object> params) {
        Map<String, String> ret = new HashMap<>();
        ret.put("code", "1");

        try {
            // ========== 参数解析 ==========
            String tableName = Util.null2String(params.get("tableName"));       // 主表名
            String mainData = Util.null2String(params.get("mainData"));         // JSON字符串
            String detailsStr = Util.null2String(params.get("details"));        // JSON数组字符串
            String creator = Util.null2String(params.get("creator"));
            if ("".equals(creator)) creator = "1";

            JSONObject mainJson = JSON.parseObject(mainData);
            JSONArray detailsArr = JSON.parseArray(detailsStr);

            RecordSet rs = new RecordSet();

            // ========== 建模表写入三件套 ==========
            // 1) 获取 modeId 和 formId
            int modeId = 0, formId = 0;
            rs.executeQuery("SELECT id, formid FROM modeinfo WHERE tablename = ?", tableName);
            if (rs.next()) {
                modeId = rs.getInt("id");
                formId = rs.getInt("formid");
            }

            // 2) 生成新记录 ID（内部自动 INSERT 含系统字段的空记录）
            String todayDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            String todayTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            ModeDataIdUpdate mode = new ModeDataIdUpdate();
            int newId = mode.getModeDataNewId(tableName, modeId, 1, 0, todayDate, todayTime);

            // 3) UPDATE 业务字段
            StringBuilder setSql = new StringBuilder("UPDATE " + tableName + " SET ");
            List<Object> setParams = new ArrayList<>();
            for (String key : mainJson.keySet()) {
                if (setParams.size() > 0) setSql.append(", ");
                setSql.append(key).append(" = ?");
                setParams.add(mainJson.get(key));
            }
            setSql.append(" WHERE id = ?");
            setParams.add(newId);
            rs.executeUpdate(setSql.toString(), setParams.toArray());

            // 4) 编号生成（如有编号字段）
            // CodeBuilder cb = new CodeBuilder(modeId, formId, newId);
            // String code = cb.getCodeBuilderRule();
            // rs.executeUpdate("UPDATE " + tableName + " SET 编号字段 = ? WHERE id = ?", code, newId);

            // 5) 权限设置
            ModeRightInfo mri = new ModeRightInfo();
            modeRight.editModeDataShare(1, modeId, newId);

            // ========== 明细表写入（支持多明细） ==========
            for (int i = 0; i < detailsArr.size(); i++) {
                JSONObject detail = detailsArr.getJSONObject(i);
                String detailTable = detail.getString("detailTable");
                JSONArray detailData = detail.getJSONArray("detailData");

                for (int j = 0; j < detailData.size(); j++) {
                    JSONObject row = detailData.getJSONObject(j);
                    StringBuilder insSql = new StringBuilder("INSERT INTO " + detailTable + " (mainid");
                    List<Object> insParams = new ArrayList<>();
                    insParams.add(newId);
                    for (String f : row.keySet()) {
                        insSql.append(", ").append(f);
                        insParams.add(row.get(f));
                    }
                    insSql.append(") VALUES (");
                    for (int k = 0; k < insParams.size(); k++) {
                        if (k > 0) insSql.append(", ");
                        insSql.append("?");
                    }
                    insSql.append(")");
                    rs.executeUpdate(insSql.toString(), insParams.toArray());
                }
            }

            ret.put("id", String.valueOf(newId));
            ret.put("msg", "写入成功");

        } catch (Exception e) {
            log.error("InsertModeDataAction error", e);
            ret.put("code", "0");
            ret.put("msg", e.getMessage());
        }
        return ret;
    }
}
```

**ESB 传参示例：**
```json
{
  "tableName": "uf_xxxtable",
  "mainData": "{\"field1\":\"value1\",\"field2\":\"value2\"}",
  "details": "[{\"detailTable\":\"uf_xxxtable_dt1\",\"detailData\":[{\"dfield1\":\"v1\"}]}]",
  "creator": "1"
}
```

### 1.5 外部系统对接 Action 模板

```java
package com.yourcompany.esb.action;

import java.util.*;
import java.net.*;
import java.security.*;
import org.apache.log4j.Logger;
import weaver.general.Util;
import weaver.conn.RecordSet;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class ExternalApiAction {
    private Logger log = Logger.getLogger(ExternalApiAction.class);

    public Map execute(Map<String, Object> params) {
        Map<String, String> ret = new HashMap<>();
        ret.put("code", "1");

        try {
            // API 配置（从 params 获取）
            String baseUrl = Util.null2String(params.get("baseUrl"));
            String apiPath = Util.null2String(params.get("apiPath"));
            String requestJson = Util.null2String(params.get("requestJson"));
            String token = Util.null2String(params.get("token"));

            // 1. 构建 HTTP 请求
            URL url = new URL(baseUrl + apiPath);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Authorization", "Bearer " + token);

            // 2. 发送请求
            conn.getOutputStream().write(requestJson.getBytes("UTF-8"));

            // 3. 处理响应
            int code = conn.getResponseCode();
            String responseBody = ""; // 读取响应流...

            // 4. 解析 JSON → 可选写入建模表

            ret.put("data", responseBody);
        } catch (Exception e) {
            log.error("ExternalApiAction error", e);
            ret.put("code", "0");
            ret.put("msg", e.getMessage());
        }
        return ret;
    }
}
```

**外部对接常见场景：**
- 银行/支付系统对接（签名、加解密、token 刷新）
- CRM/ERP 系统数据同步
- 第三方 API 数据拉取写入建模表

---

## 二、Job 开发模板

ESB 定时任务，入口与 Action 相同，无基类约束：

```java
package com.yourcompany.esb.job;

import java.util.*;
import org.apache.log4j.Logger;
import weaver.general.Util;
import weaver.conn.RecordSet;

public class XxxJob {
    private Logger log = Logger.getLogger(XxxJob.class);

    public Map execute(Map<String, Object> params) {
        Map<String, String> ret = new HashMap<>();
        ret.put("code", "1");

        try {
            log.info("XxxJob start");
            // 从 params 取 ESB 配置的参数
            String param1 = Util.null2String(params.get("param1"));

            RecordSet rs = new RecordSet();

            // 定时任务逻辑...

            ret.put("msg", "执行成功");
        } catch (Exception e) {
            log.error("XxxJob error", e);
            ret.put("code", "0");
            ret.put("msg", e.getMessage());
        }
        return ret;
    }
}
```

**Job 常见场景：**
- 组织架构同步（员工、部门同步到外部系统）
- 数据定时同步/拉取
- 定时推送通知