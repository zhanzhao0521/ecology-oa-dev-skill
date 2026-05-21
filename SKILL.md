---
name: ecology-oa-dev
version: "2.1.0"
author: zhanzhao
description: 泛微 Ecology OA 二次开发 Skill。Action/Job 代码模板、ESB 统一入口、前端 JS 扩展（WfForm/ModeForm/ModeList）、建模表写入、E9 系统表结构。触发词：泛微OA开发、Ecology二次开发、OA Action、ESB接口、建模表写入、WfForm、ModeForm、ModeList
tags: [ecology, oa, weaver, java, esb]
---

# 泛微 Ecology OA 二次开发 Skill

## 首次使用配置

**生成 Action/Job 代码前，必须确认公司包名（`{yourcompany}`），持久化到项目 MEMORY.md。**
1. 检查项目 `MEMORY.md` 是否已有 `公司包名` 字段
2. 没有 → 向用户询问 → 写入 `MEMORY.md`：`- 公司包名: xxx（代码路径 src/com/xxx/esb/）`
3. 之后所有代码中 `{yourcompany}` 替换为实际包名

## 项目结构

```
src/com/{yourcompany}/esb/
├── action/    # ESB/流程 Action（校验、数据导入、同步、邮件、外部对接等）
└── job/       # 定时任务
```

> 前端 JS 扩展（WfForm/ModeForm/ModeList）在 OA 后台配置，不需要 Java 文件，需要后端数据时通过 ESB Action URL 调用 action/ 下的类。

## 组件速查

| 类型 | 位置 | 触发场景 | 入口 |
|------|------|----------|------|
| Action | action/ | ESB 调用 / 流程节点 / 前端 JS | `Map execute(Map params)` |
| Job | job/ | ESB 定时任务调度 | `Map execute(Map params)` |
| 前端 JS | OA 后台配置 | 流程表单 / 建模卡片 / 建模列表 | JavaScript 脚本 |

> **ESB 统一入口**：Action 和 Job 通过 ESB 功能在线配置管理，无需重启 OA。前端 JS 通过 ESB Action URL 调用后端。

## 开发规范速查

**命名**：Action 类名 = 功能描述 + `Action`（CheckXxxAction / SendXxxAction / SyncXxxAction / InsertXxxAction）

**返回值**：后端 `code="1"` = 成功，`code="0"` = 失害；ESB 封装后前端接收 `code="100"` = 成功，≠ `"100"` = 失败

**日志**：`log.info("params|" + params)` 入参 → `log.info("step1 result|" + value)` 关键节点 → `log.error("XxxAction error", e)` 异常

**关键注意**：
- `getModeDataNewId()` 内部已 INSERT 空记录，之后只需 UPDATE 业务字段
- 建模表 UPDATE 必须带 `modedatamodifier` + `modedatamodifydatetime`
- 建模表主键 `id`，明细表关联字段 `mainid`
- `RecordSet` 默认 weaver 数据源；内部数据源用 `new RecordSet("CommonConstant.DB_INNER_SYS")`

## 参考文档索引

### 后端

| 文档 | 内容 |
|------|------|
| `references/backend-api-quickref.md` | 核心工具类、建模表写入三件套、HTTP/JSON/SQL 速查 |
| `references/action-templates.md` | Action/Job 完整代码模板（校验/邮件/建模导入/外部对接） |
| `references/dev-scenarios.md` | 校验/同步/对接等完整场景示例 |
| `references/E9-table-structures.md` | E9 系统表结构参考 |
| `references/common-utils/EmailHandler.java` | 邮件发送工具类源码 |
| `references/common-utils/FileHandler.java` | 附件读取/解压工具类源码 |

### 前端

| 文档 | 内容 |
|------|------|
| `references/frontend-api-quickref.md` | WfForm/ModeForm/ModeList 对比速查 + ESB 调用模式 |
| `references/frontend-wfform.md` | WfForm 完整 API + 场景示例 |
| `references/frontend-modeform.md` | ModeForm 完整 API + WfForm 差异对照 |
| `references/frontend-modelist.md` | ModeList 完整 API |
| `references/frontend-button-templates.md` | 前端按钮 JS 模板（列表/卡片/确认框/字段读取） |