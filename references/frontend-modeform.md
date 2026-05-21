# 建模卡片 JS 开发（ModeForm）

> 本文件从 SKILL.md 拆出，包含 ModeForm API 完整文档。需要时由 SKILL.md 引用加载。

E9 建模卡片页面通过全局对象 `window.ModeForm` 操作字段、绑定事件、控制明细行等。所有代码在建模卡片页面上下文中执行。

## 概述与开发方式

**ModeForm 全局对象**：建模卡片页面加载后自动注入 `window.ModeForm`，提供字段操作、事件注册、明细表控制、卡片提交等全部接口。

**与 WfForm 的区别**：
- `ModeForm` 用于建模表单（卡片页面），`WfForm` 用于流程表单
- `ModeForm.convertFieldNameToId` 第2个参数是"表单标示"（main/detail_1），第3个参数是"是否需要field字符串前缀"（默认true）
- `ModeForm` 独有接口：getCardUrlInfo、reloadCard、doCardSubmit、slideOpenModal、appendSubmitParam、getCardSubmitExpendId、closePageBySlide

**三种代码开发方式**：

| 方式 | 说明 | 适用场景 |
|------|------|----------|
| 模板代码块 | 后台建模设置→表单模板中直接编写 JS | 简单逻辑、快速验证 |
| 路径自定义页面 | 后台建模设置→自定义页面引用外部 JS 文件 | 复杂逻辑、需要版本管理 |
| 全局 custompage | `modeinfo.custompage` 字段配置全局自定义页面 | 全模块通用逻辑 |

## 字段基础操作

### convertFieldNameToId — 字段名转字段ID

```javascript
// 参数：fieldName, symbol(表单标示main/detail_1), prefix(是否需要field字符串前缀,默认true)
var fieldId = ModeForm.convertFieldNameToId("field_name", "main");       // "field123"
var fieldId = ModeForm.convertFieldNameToId("field_name", "detail_1");   // "field456"
var fieldId = ModeForm.convertFieldNameToId("field_name", "main", false); // "123"（纯数字）
```

> **注意**：ModeForm 的第2个参数 `symbol` 是表单标示（main/detail_1），与 WfForm 的分隔符含义不同。

### getFieldValue — 获取字段值

```javascript
// 主表字段
var val = ModeForm.getFieldValue("field123");

// 明细表字段（需带行号）
var detailVal = ModeForm.getFieldValue("field456_0");  // 第0行
```

### changeFieldValue — 修改字段值

```javascript
// 主表字段
ModeForm.changeFieldValue("field123", {
    value: "新值"
});

// 浏览按钮字段（value格式为对象数组 [{id, name}]）
ModeForm.changeFieldValue("field123", {
    value: [{id: "1", name: "张三"}]
});

// 明细表字段
ModeForm.changeFieldValue("field456_0", {
    value: "明细新值"
});
```

### changeFieldAttr — 修改字段属性

```javascript
// viewAttr 值说明：
// 1=只读, 2=可编辑, 3=必填, 4=隐藏标签及内容, 5=隐藏行
ModeForm.changeFieldAttr("field123", 1);  // 设置为只读
ModeForm.changeFieldAttr("field123", 3);  // 设置为必填
ModeForm.changeFieldAttr("field123", 5);  // 隐藏行
```

### changeSingleField — 修改单个字段（含属性）

```javascript
ModeForm.changeSingleField("field123", {
    value: "新值",
    viewAttr: 3  // 同时修改属性
});
```

### changeMoreField — 批量修改多个字段

```javascript
ModeForm.changeMoreField({
    "field123": {value: "值1"},
    "field456": {value: "值2", viewAttr: 2}
});
```

## 明细表操作

### addDetailRow — 新增明细行

```javascript
// 无初始数据
ModeForm.addDetailRow("detail_1");

// 带初始数据（浏览按钮value格式为对象数组 [{id, name}]）
ModeForm.addDetailRow("detail_1", {
    "field456": {value: "初始值"},
    "field789": {value: [{id: "1", name: "选项A"}]}  // 浏览按钮
});
```

### delDetailRow — 删除明细行

```javascript
ModeForm.delDetailRow("detail_1", "0");  // 删除第0行
```

### checkDetailRow — 选中/勾选明细行

```javascript
// needClearBeforeChecked: 是否先清除之前的选中
ModeForm.checkDetailRow("detail_1", "0", true);  // 选中第0行，清除之前选中
```

### getDetailAllRowIndexStr — 获取所有行序号

```javascript
var rowStr = ModeForm.getDetailAllRowIndexStr("detail_1");  // "0,1,2,3"
```

### getDetailRowKey — 获取明细行Key

```javascript
var key = ModeForm.getDetailRowKey("detail_1", "0");
```

### setDetailAddUseCopy — 设置明细新增是否使用复制

```javascript
ModeForm.setDetailAddUseCopy("detail_1", true);  // 新增行时复制上一行数据
```

### getDetailRowSerailNum — 获取明细行序号（KB900190800+）

```javascript
var serialNum = ModeForm.getDetailRowSerailNum("detail_1", "0");
```

### getDetailRowCount — 获取明细行总数（KB900190800+）

```javascript
var count = ModeForm.getDetailRowCount("detail_1");
```

### controlDetailRowDisplay — 控制明细行显示/隐藏（KB900190800+）

```javascript
ModeForm.controlDetailRowDisplay("detail_1", "0", true);   // 显示第0行
ModeForm.controlDetailRowDisplay("detail_1", "0", false);  // 隐藏第0行
```

### controlDetailRowDisableCheck — 控制明细行是否禁止勾选（KB900190800+）

```javascript
ModeForm.controlDetailRowDisableCheck("detail_1", "0", true);   // 禁止勾选
ModeForm.controlDetailRowDisableCheck("detail_1", "0", false);  // 允许勾选
```

### getDetailCheckedRowKey — 获取已勾选的明细行Key（KB900190800+）

```javascript
var keys = ModeForm.getDetailCheckedRowKey("detail_1");  // 返回已勾选行的key数组
```

> **注意**：新增行返回空key。

### getDetailCheckedRowIndexStr — 获取已勾选的明细行序号（KB900190800+）

```javascript
var indexStr = ModeForm.getDetailCheckedRowIndexStr("detail_1");  // "0,2"
```

## 浏览按钮与选择框

### appendBrowserDataUrlParam — 浏览按钮追加URL参数（KB900190700+）

```javascript
// 为浏览按钮弹窗URL追加自定义参数
ModeForm.appendBrowserDataUrlParam("field123", {
    customParam1: "value1",
    customParam2: "value2"
});
```

### getBrowserShowName — 获取浏览按钮显示名称

```javascript
var showName = ModeForm.getBrowserShowName("field123");  // "张三"
```

### removeSelectOption — 移除选择框选项

```javascript
ModeForm.removeSelectOption("field123", ["选项1", "选项2"]);
```

### controlSelectOption — 控制选择框可选选项

```javascript
ModeForm.controlSelectOption("field123", ["选项A", "选项B"]);  // 只允许选A和B
```

### getSelectShowName — 获取选择框当前显示名称（KB900190800+）

```javascript
var name = ModeForm.getSelectShowName("field123");
```

## 卡片特有操作

### getCardUrlInfo — 获取卡片URL信息（ModeForm独有）

```javascript
var urlInfo = ModeForm.getCardUrlInfo();
// 返回: {billid, formId, modeId, modeName, modedatastatus, selectCategory, type}
```

### reloadCard — 重新加载卡片（ModeForm独有）

```javascript
// 无参数重新加载
ModeForm.reloadCard();

// 带参数重新加载
ModeForm.reloadCard({billid: "123", modeId: "66"});
```

### doCardSubmit — 卡片提交（ModeForm独有）

```javascript
ModeForm.doCardSubmit({
    pageexpandid: "expand1",
    issystemflag: "1",
    btntype: "1",
    isRefreshto: true,
    callBack: function(billid) {
        console.log("提交成功，billid=" + billid);
    }
});
```

### doRightBtnEvent — 右侧按钮事件（KB900200101+，ModeForm独有）

```javascript
ModeForm.doRightBtnEvent("btn_type");
```

### slideOpenModal — 侧滑打开页面（KB900200101+，ModeForm独有）

```javascript
// bool: true=打开, false=关闭; percent: 页面宽度占比, 默认70
ModeForm.slideOpenModal(true, '/spa/cube/index.html#/main/cube/card?billid=4&type=2&modeId=8888&formId=-1041&guid=card', 70);
```

### appendSubmitParam — 提交追加参数（KB900200801+，ModeForm独有）

```javascript
// 推荐cus_开头，提交时追加到请求参数中
ModeForm.appendSubmitParam({cus_param1: "value1", cus_param2: "value2"});
```

### getCardSubmitExpendId — 获取卡片提交扩展ID（KB900191000+，ModeForm独有）

```javascript
var expendId = ModeForm.getCardSubmitExpendId();
```

### closePageBySlide — 关闭滑动窗口（ModeForm独有）

```javascript
ModeForm.closePageBySlide();
```

## 消息与确认

### showMessage — 显示消息

```javascript
// type: 1=信息, 2=警告, 3=错误; duration: 显示时长(秒)
ModeForm.showMessage("操作成功", 1, 3);
ModeForm.showMessage("请填写必填项", 2, 5);
```

### showConfirm — 显示确认框

```javascript
ModeForm.showConfirm("确认删除吗？", function(){
    alert("删除成功");
});

// 带取消事件和自定义按钮名称
ModeForm.showConfirm("请问是否需要技术协助？", function(){
    alert("点击确认");
}, function(){
    alert("点击取消");
}, {
    title: "信息确认",       // 弹框title，仅PC端有效
    okText: "需要",          // 确认按钮文字
    cancelText: "不需要"     // 取消按钮文字
});
```

### showModalMsg — 显示弹窗消息（KB900190800+）

```javascript
// msg支持HTML, type: 1=信息, 2=警告, 3=错误
ModeForm.showModalMsg("标题", "<b>内容</b>", 1);
```

### controlBtnDisabled — 控制按钮禁用

```javascript
ModeForm.controlBtnDisabled("btn_submit", true);   // 禁用提交按钮
ModeForm.controlBtnDisabled("btn_submit", false);  // 启用提交按钮
```

## 字段事件与渲染

### bindFieldChangeEvent — 主表字段值变化事件

```javascript
ModeForm.bindFieldChangeEvent("field123,field456", function(id, value){
    console.log("字段" + id + "值变为" + value);
});
```

### bindDetailFieldChangeEvent — 明细字段值变化事件

```javascript
// fieldMarkStr不能有下划线标示（如detail_1），直接用字段ID
ModeForm.bindDetailFieldChangeEvent("field456", function(id, rowIndex, value){
    console.log("明细字段" + id + "第" + rowIndex + "行值变为" + value);
});
```

### bindFieldAction — 字段DOM事件绑定

```javascript
// type: onblur/onfocus/onclick/ondbclick/mouseover/mouseout
ModeForm.bindFieldAction("onclick", "field123", function(fieldid, rowIndex){
    console.log("点击了字段" + fieldid);
});
```

### controlDateRange — 日期范围控制

```javascript
// 仅日期类型字段，start/end为日期字符串
ModeForm.controlDateRange("field123", "2024-01-01", "2024-12-31");
```

### overrideBrowserProp — 浏览按钮属性覆盖（谨慎使用）

```javascript
ModeForm.overrideBrowserProp("field123", {
    // 自定义浏览按钮弹窗参数
});
```

### proxyFieldComp — 字段组件代理（仅单行文本varchar）

```javascript
// range: 1=替换整个组件, 2=在组件前插入, 3=在组件后插入
ModeForm.proxyFieldComp("field123", ReactComponent, 1);
```

### afterFieldComp — 字段组件后置渲染

```javascript
ModeForm.afterFieldComp("field123", ReactComponent, 2);
```

### proxyFieldContentComp — 字段内容组件代理（KB900191001+）

```javascript
// 优先级高于 proxyFieldComp/afterFieldComp
// fieldid格式: $fieldid$
ModeForm.proxyFieldContentComp("$field123$", function(info, compFn){
    // info: 字段信息, compFn: 原渲染函数
    return CustomComponent;
});
```

### generateFieldContentComp — 生成字段内容组件（KB900191001+）

```javascript
var comp = ModeForm.generateFieldContentComp("field123");
```

## 注册自定义事件

### registerCheckEvent — 卡片操作校验（KB900190800+）

```javascript
// 有回调=放行，无回调=阻断
ModeForm.registerCheckEvent(ModeForm.OPER_ADDROW + "1", function(callback){
    // 校验逻辑
    callback();  // 放行
    // return;   // 阻断
});
```

**操作类型常量**：

| 常量 | 说明 |
|------|------|
| `ModeForm.OPER_ADDROW` | 添加明细行 |
| `ModeForm.OPER_DELROW` | 删除明细行 |

> **注意**：`+ "1"` 中的 `1` 是明细表序号。

### registerAction — 明细表操作事件（KB900190800+）

```javascript
ModeForm.registerAction(ModeForm.ACTION_ADDROW + "1", function(index){
    console.log("添加了第" + index + "行");
});

ModeForm.registerAction(ModeForm.ACTION_DELROW + "1", function(index){
    console.log("删除了第" + index + "行");
});
```

## 全局方法与其它

### getFieldInfo — 获取字段信息

```javascript
var info = ModeForm.getFieldInfo("field123");
// 返回: {fieldhtmltype, fieldtype, fieldname, fieldlabel, viewattr}
```

### getFieldCurViewAttr — 获取字段当前显示属性

```javascript
var attr = ModeForm.getFieldCurViewAttr("field123");  // 1/2/3/4/5
```

### getCurrentUserInfo — 获取当前用户信息（KB900190800+）

```javascript
var userInfo = ModeForm.getCurrentUserInfo();
// 返回: {userid, username, jobs, subcompanyid, subcompanyname, deptid, deptname, icon}
```

### setTextFieldEmptyShowContent — 文本字段空值显示内容（KB900190800+）

```javascript
// 仅支持: 单行文本/整数/浮点/千分位/多行文本(非html)
ModeForm.setTextFieldEmptyShowContent("field123", "请输入...");
```

### controlRadioPrintText — 控制单选框打印文本（KB900190800+）

```javascript
ModeForm.controlRadioPrintText("field123");
```

### 页面 Loading

```javascript
ecCom.WeaLoadingGlobal.start();   // 开始loading
ecCom.WeaLoadingGlobal.end();     // 结束loading
ecCom.WeaLoadingGlobal.destroy(); // 销毁loading
```

### 异步请求

```javascript
ecCom.WeaTools.callApi(url, method, params, type);
// 示例：
ecCom.WeaTools.callApi("/api/xxx", "GET", {key: "value"}, "json");
```

### 关闭窗口

```javascript
// 关闭弹出窗口
window.close();
// 关闭滑动窗口
ModeForm.closePageBySlide();
```

## E8 兼容对照表与 WfForm vs ModeForm 差异

### E8 旧方法 → E9 新方法

| E8 旧方法 | E9 新方法 |
|-----------|-----------|
| `checkCustomize` | `ModeForm.registerCheckEvent()` |
| `bindPropertyChange` | `ModeForm.bindFieldChangeEvent()` |
| `_customAddFun{groupid}` | `ModeForm.registerAction(ModeForm.ACTION_ADDROW)` |
| `_customDelFun{groupid}` | `ModeForm.registerAction(ModeForm.ACTION_DELROW)` |
| jQuery 操作 | 不推荐 |
| JS 原生操作 | 不允许 |

### WfForm vs ModeForm 差异对照表

| 接口名 | WfForm | ModeForm | 关键差异 |
|--------|---------|-----------|----------|
| convertFieldNameToId | 第2参数=分隔符(如",") | 第2参数=表单标示(如"main"/"detail_1") | **参数含义完全不同** |
| getFieldValue | `WfForm.getFieldValue("field123")` | `ModeForm.getFieldValue("field123")` | 用法相同 |
| changeFieldValue | `WfForm.changeFieldValue("field123", {value:...})` | `ModeForm.changeFieldValue("field123", {value:...})` | 用法相同 |
| changeFieldAttr | viewAttr 1-5 | viewAttr 1-5 | 相同 |
| showMessage | `(msg, type, duration)` | `(msg, type, duration)` | 相同 |
| showConfirm | `(msg, okFn, cancelFn, otherInfo)` | `(msg, okFn, cancelFn, otherInfo)` | 相同 |
| addDetailRow | `(detailMark, initData)` | `(detailMark, initData)` | detailMark格式相同("detail_1") |
| delDetailRow | `(detailMark, rowIndex)` | `(detailMark, rowIndex)` | 相同 |
| bindFieldChangeEvent | `(fieldIdStr, callback)` | `(fieldIdStr, callback)` | 相同 |
| registerCheckEvent | `WfForm.OPER_SAVE/SUBMIT/REJECT/...` | `ModeForm.OPER_ADDROW/DELROW` | **操作类型常量不同！** WfForm有流程操作，ModeForm只有明细行操作 |
| registerAction | `WfForm.ACTION_ADDROW/DELROW/EDITDETAILROW/...` | `ModeForm.ACTION_ADDROW/DELROW` | WfForm支持更多Action类型 |
| getFieldInfo | `(fieldId)` → 含requestid等 | `(fieldId)` → 含billid等 | 返回结构略有差异 |
| controlBtnDisabled | `(btnId, disabled)` | `(btnId, disabled)` | 相同 |
| getBaseInfo | ✅ 获取流程基本信息 | ❌ 不存在 | WfForm独有 |
| getGlobalStore | ✅ 获取全局状态 | ❌ 不存在 | WfForm独有 |
| verifyFormRequired | ✅ 触发必填验证 | ❌ 不存在 | WfForm独有 |
| 签字意见 | ✅ 完整签字意见API | ❌ 不存在 | WfForm独有 |
| getCardUrlInfo | ❌ 不存在 | ✅ 获取卡片URL信息 | ModeForm独有 |
| reloadCard | ❌ 不存在 | ✅ 重新加载卡片 | ModeForm独有 |
| doCardSubmit | ❌ 不存在 | ✅ 卡片提交 | ModeForm独有 |
| slideOpenModal | ❌ 不存在 | ✅ 侧滑打开页面 | ModeForm独有 |
| closePageBySlide | ❌ 不存在 | ✅ 关闭滑动窗口 | ModeForm独有 |
| appendSubmitParam | ❌ 不存在 | ✅ 提交追加参数 | ModeForm独有 |
| getCardSubmitExpendId | ❌ 不存在 | ✅ 获取提交扩展ID | ModeForm独有 |