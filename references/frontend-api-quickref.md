# 前端 API 对比速查

> WfForm / ModeForm / ModeList 三大前端对象的接口对比与选型速查。需要时由 SKILL.md 引用加载。

---

## 一、场景选型

| 场景 | 全局对象 | 页面类型 | 详细文档 |
|------|----------|----------|----------|
| 流程表单页面 | `window.WfForm` | 流程审批/查看 | `frontend-wfform.md` |
| 建模卡片页面 | `window.ModeForm` | 建模表单查看/编辑 | `frontend-modeform.md` |
| 建模查询列表页面 | `window.ModeList` | 建模数据列表 | `frontend-modelist.md` |

---

## 二、核心接口对比

| 接口 | WfForm | ModeForm | ModeList |
|------|--------|----------|----------|
| 获取字段值 | `getFieldValue("field110")` | `getFieldValue("field123")` | ❌ |
| 修改字段值 | `changeFieldValue("field110", {value:...})` | `changeFieldValue("field123", {value:...})` | ❌ |
| 修改字段属性 | `changeFieldAttr("field110", 1~5)` | `changeFieldAttr("field123", 1~5)` | ❌ |
| 添加明细行 | `addDetailRow("detail_1", initData)` | `addDetailRow("detail_1", initData)` | ❌ |
| 字段值变化事件 | `bindFieldChangeEvent(fields, cb)` | `bindFieldChangeEvent(fields, cb)` | ❌ |
| 操作校验 | `registerCheckEvent(OPER, cb)` | `registerCheckEvent(OPER, cb)` | ❌ |
| 获取选中ID | ❌ | ❌ | `getCheckedID()` |
| 刷新 | `reloadPage()` | `reloadCard()` | `reloadTable()` |
| 提示消息 | `showMessage(msg, type, dur)` | `showMessage(msg, type, dur)` | `showMessage(msg, type, dur)` |

---

## 三、关键差异

- **WfForm** 的 `convertFieldNameToId` 第2参数是**分隔符**；**ModeForm** 的第2参数是**表单标示**（main/detail_1）
- **WfForm** 的 `registerCheckEvent` 支持 `OPER_SAVE/SUBMIT/REJECT` 等流程操作；**ModeForm** 只支持 `OPER_ADDROW/DELROW`
- **ModeForm** 独有：`getCardUrlInfo`, `reloadCard`, `doCardSubmit`, `slideOpenModal`, `appendSubmitParam`
- **ModeList** 独有：`getCheckedID`, `clearChecked`, `setAllChecked`, `reloadTable`, `openCustomDialog`, `getTableDatas`

---

## 四、前端 JS 调用后端 ESB Action

前端最常用的联动模式：**前端 JS → 调用后端 ESB Action → 返回结果前端处理**

```
ESB Action URL: /api/esb/oa/execute?eventkey={Action类名}&params={JSON参数}
```

**ESB 封装机制**：ESB 应用模块会在后端 Action 返回结果上再套一层。后端返回 `code="1"` → 前端接收 `code="100"`；后端返回 `code="0"` → 前端接收的 code 不等于 `"100"`。前端判断 `code == '100'` 即为成功。

**按钮模板场景对照**：

| 场景 | 推荐模板 | 详见 |
|------|----------|------|
| 列表页按钮（选中行操作） | 列表页按钮模板 | `frontend-button-templates.md` → 模板二 |
| 卡片页按钮（当前卡片操作） | 卡片页按钮模板 | `frontend-button-templates.md` → 模板三 |
| 操作前确认 | 带确认框模板 | `frontend-button-templates.md` → 模板四 |
| 读取表单字段传参 | 带字段值读取模板 | `frontend-button-templates.md` → 模板五 |
| jQuery.ajax 方式 | jQuery 模板 | `frontend-button-templates.md` → 模板六 |
