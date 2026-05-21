# 流程表单 JS 开发（WfForm）

> 本文件从 SKILL.md 拆出，包含 WfForm API 完整文档。需要时由 SKILL.md 引用加载。

E9 流程表单前端通过全局对象 `window.WfForm` 操作字段、绑定事件、控制明细行等。所有代码在流程表单页面上下文中执行。

## 概述与开发方式

**WfForm 全局对象**：流程表单页面加载后自动注入 `window.WfForm`，提供字段操作、事件注册、明细表控制等全部接口。

**判断移动端**：
```javascript
WfForm.isMobile();  // true=移动端, false=PC端
```

**三种代码开发方式**：

| 方式 | 说明 | 适用场景 |
|------|------|----------|
| 模板代码块 | 后台流程设置→表单模板中直接编写 JS | 简单逻辑、快速验证 |
| 路径自定义页面 | 后台路径设置→自定义页面引用外部 JS 文件 | 复杂逻辑、需要版本管理 |
| 全局 custompage | `workflow_form_custompage` 表配置全局自定义页面 | 全流程通用逻辑 |

**PC/移动端打开流程表单的 URL**：
- PC：`/workflow/request/ViewRequestForwardSPA.jsp?requestid={requestid}`
- 移动：`/spa/workflow/static4mobile/index.html#/req?requestid={requestid}`

## 字段基础操作接口

### convertFieldNameToId — 字段名转字段ID

```javascript
// 主表字段
var fieldId = WfForm.convertFieldNameToId("field_name");
// → "field110"（返回格式 field${id}）

// 明细字段（symbol 默认 "_"）
var detailFieldId = WfForm.convertFieldNameToId("detail_field", "_", true);
// → "field110_1"（_行号后缀用于操作具体行）
```

| 参数 | 类型 | 说明 |
|------|------|------|
| fieldname | string | 字段数据库名称 |
| symbol | string | 分隔符，默认 `_` |
| prefix | boolean | 是否明细字段，默认 false |

### getFieldValue — 获取字段值

```javascript
// 主表字段
var val = WfForm.getFieldValue("field110");
// → "张三"（浏览按钮返回ID，如 "2"）

// 明细字段（带行号）
var detailVal = WfForm.getFieldValue("field110_1");
// → 第1行的字段值
```

> 字段标识格式：`field${字段ID}_${明细行号}`，主表无行号后缀。

### changeFieldValue — 修改字段值

```javascript
// 普通字段赋值
WfForm.changeFieldValue("field110", {
    value: "新值"
});

// 浏览按钮赋值（必须带 specialobj）
WfForm.changeFieldValue("field110", {
    value: "2,3",
    specialobj: [
        {id: "2", name: "张三"},
        {id: "3", name: "李四"}
    ]
});

// 选择框赋值（Check框）
WfForm.changeFieldValue("field110", {
    value: "1"  // 0=未勾选, 1=勾选
});
```

### changeFieldAttr — 修改字段属性

```javascript
WfForm.changeFieldAttr("field110", 1);  // 1=只读
WfForm.changeFieldAttr("field110", 2);  // 2=可编辑
WfForm.changeFieldAttr("field110", 3);  // 3=必填
WfForm.changeFieldAttr("field110", 4);  // 4=隐藏标签及内容
WfForm.changeFieldAttr("field110", 5);  // 5=隐藏所在行
```

| viewAttr | 效果 |
|----------|------|
| 1 | 只读 |
| 2 | 可编辑 |
| 3 | 必填 |
| 4 | 隐藏标签及内容 |
| 5 | 隐藏所在行 |

### changeSingleField — 同时修改值和属性

```javascript
WfForm.changeSingleField("field110",
    {value: "新值"},                    // valueInfo
    {viewAttr: 3}                       // variableInfo（属性变更）
);
```

### changeMoreField — 批量修改

```javascript
WfForm.changeMoreField({
    "field110": {value: "值1"},
    "field111": {value: "2", specialobj: [{id: "2", name: "张三"}]},
    "field112": {value: ""}
}, {
    "field110": {viewAttr: 2},
    "field112": {viewAttr: 4}
});
// 第1参数：值变更对象；第2参数：属性变更对象（可选）
```

### triggerFieldAllLinkage — 触发字段联动

```javascript
// 手动触发某字段的所有联动规则
WfForm.triggerFieldAllLinkage("field110");
```

### getFieldInfo — 获取字段信息

```javascript
var info = WfForm.getFieldInfo("110");
// 返回 JSON: {htmltype, detailtype, fieldname, fieldlabel, viewattr, ...}
```

### getFieldCurViewAttr — 获取实时属性

```javascript
var attr = WfForm.getFieldCurViewAttr("field110_1");
// → 1/2/3/4/5
```

## 字段事件绑定与自定义渲染

### bindFieldChangeEvent — 主表字段值变化事件

```javascript
WfForm.bindFieldChangeEvent("field110,field111", function(obj, id, value){
    console.log("字段ID:" + id + " 新值:" + value);
    // 修改本字段值需用 setTimeout 避免循环触发
    if(id === "field110"){
        setTimeout(function(){
            WfForm.changeFieldValue("field111", {value: "联动值"});
        }, 0);
    }
});
```

### bindDetailFieldChangeEvent — 明细字段值变化事件

```javascript
WfForm.bindDetailFieldChangeEvent("field110", function(id, rowIndex, value){
    console.log("字段:" + id + " 行号:" + rowIndex + " 新值:" + value);
});
```

### bindFieldAction — 鼠标/键盘事件

```javascript
WfForm.bindFieldAction("onblur", "field110,field111", function(id){
    console.log("字段" + id + "失焦");
});

// 支持类型：onblur / onfocus / onclick / ondbclick / mouseover / mouseout
```

### proxyFieldComp — 代理渲染单行文本框

```javascript
// 替换字段的渲染组件（KB900190407+）
WfForm.proxyFieldComp("field110", function(el, range){
    // el: 字段DOM容器, range: 作用范围
    return React.createElement("input", {
        type: "text",
        defaultValue: WfForm.getFieldValue("field110"),
        onChange: function(e){
            WfForm.changeFieldValue("field110", {value: e.target.value});
        }
    });
});
```

### afterFieldComp — 追加渲染

```javascript
// 在字段组件后面追加内容（KB900190407+）
WfForm.afterFieldComp("field110", function(el, range){
    return React.createElement("span", null, " (提示文字)");
});
```

### proxyFieldContentComp — 函数式自定义渲染

```javascript
// 完全自定义字段渲染（KB900190701+）
WfForm.proxyFieldContentComp("110", function(info, compFn){
    // info: 字段信息, compFn: 原始渲染函数
    return React.createElement("div", null,
        compFn(info),  // 保留原组件
        React.createElement("button", {onClick: function(){/*...*/}}, "操作")
    );
});
```

## 明细表操作接口

### addDetailRow — 添加明细行

```javascript
// 添加空行
WfForm.addDetailRow("detail_1");

// 添加行并初始化字段值
WfForm.addDetailRow("detail_1", {
    "field110": {value: "初始值"},
    "field111": {value: "2", specialobj: [{id: "2", name: "张三"}]}
});
```

### delDetailRow — 删除明细行

```javascript
// 删除指定行
WfForm.delDetailRow("detail_1", "1");     // 删除第1行
WfForm.delDetailRow("detail_1", "1,2,3"); // 删除多行
WfForm.delDetailRow("detail_1", "all");   // 删除全部
```

### checkDetailRow — 选中/清除选中行

```javascript
WfForm.checkDetailRow("detail_1", "1,2", true);  // 选中第1、2行
WfForm.checkDetailRow("detail_1", "1", false);    // 清除第1行选中
```

### getDetailAllRowIndexStr — 获取所有行标示

```javascript
var rowStr = WfForm.getDetailAllRowIndexStr("detail_1");
// → "1,2,3,5,8"（已有行号，逗号分隔）

// 遍历明细行
var rows = WfForm.getDetailAllRowIndexStr("detail_1").split(",");
for(var i = 0; i < rows.length; i++){
    var rowIndex = rows[i];
    var val = WfForm.getFieldValue("field110_" + rowIndex);
    console.log("行" + rowIndex + "值:" + val);
}
```

### getDetailCheckedRowIndexStr — 获取选中行标示

```javascript
var checked = WfForm.getDetailCheckedRowIndexStr("detail_1");
// → "2,5"（KB900190501+）
```

### controlDetailRowDisableCheck — 禁用勾选框

```javascript
WfForm.controlDetailRowDisableCheck("detail_1", "1,3", true);   // 禁用勾选
WfForm.controlDetailRowDisableCheck("detail_1", "1,3", false);  // 恢复勾选
```

### controlDetailRowDisplay — 显示/隐藏行

```javascript
WfForm.controlDetailRowDisplay("detail_1", "2,4", true);   // 隐藏第2、4行
WfForm.controlDetailRowDisplay("detail_1", "2,4", false);  // 显示第2、4行
```

### getDetailRowKey — 获取行数据库主键

```javascript
var key = WfForm.getDetailRowKey("field110_1");
// → 数据库主键ID（新行返回 -1）
```

### getDetailRowCount — 获取总行数

```javascript
var count = WfForm.getDetailRowCount("detail_1");
```

### setDetailAddUseCopy — 添加行复制最后一行

```javascript
WfForm.setDetailAddUseCopy("detail_1", true);   // 添加行时复制最后一行数据
WfForm.setDetailAddUseCopy("detail_1", false);  // 添加空行
```

### getDetailRowSerailNum — 行标识转序号

```javascript
var serialNum = WfForm.getDetailRowSerailNum("detail_1", "5");
// → 3（第3行，KB900190601+）
```

## 常用全局接口

### getBaseInfo — 获取流程基本信息

```javascript
var base = WfForm.getBaseInfo();
// 返回: {requestid, workflowid, nodeid, formid, isbill, nodetype, ...}
```

### getGlobalStore — 获取全局状态

```javascript
var store = WfForm.getGlobalStore();
var userId = store.commonParam.currentUserid;
var userName = store.commonParam.lastname;
var nodeName = store.commonParam.nodename;
```

### showMessage — 提示消息

```javascript
WfForm.showMessage("操作成功", 3, 2);  // 3=成功, 显示2秒
WfForm.showMessage("请先填写必填项", 2, 5);  // 2=错误/警告, 显示5秒
WfForm.showMessage("提示信息", 1, 3);  // 1=警告
WfForm.showMessage("一般信息", 4, 3);  // 4=一般
```

| type | 效果 |
|------|------|
| 1 | 警告（黄色） |
| 2 | 错误（红色） |
| 3 | 成功（绿色） |
| 4 | 一般（蓝色） |

### showConfirm — 确认框

```javascript
WfForm.showConfirm("确认提交吗？", function(){
    // 点击确定
    console.log("确认");
}, function(){
    // 点击取消
    console.log("取消");
}, {
    okText: "确定提交",      // 自定义按钮名称（可选）
    cancelText: "再想想"     // 自定义取消按钮名称（可选）
});
```

### controlBtnDisabled — 置灰/恢复按钮

```javascript
WfForm.controlBtnDisabled(true);   // 置灰所有操作按钮
WfForm.controlBtnDisabled(false);  // 恢复按钮
```

### doRightBtnEvent — 调用右键按钮

```javascript
WfForm.doRightBtnEvent(WfForm.BTN_SUBMIT);       // 提交
WfForm.doRightBtnEvent(WfForm.BTN_WFSAVE);       // 保存
WfForm.doRightBtnEvent(WfForm.BTN_REJECTNAME);   // 退回
```

### reloadPage — 刷新页面

```javascript
WfForm.reloadPage();  // 刷新当前流程表单
WfForm.reloadPage({requestid: "123"});  // 带参数刷新
```

### appendSubmitParam — 扩展提交参数

```javascript
// 自定义参数随提交一起传递（建议 cus_ 开头，KB900190801+）
WfForm.appendSubmitParam({
    cus_param1: "value1",
    cus_param2: "value2"
});
```

### verifyFormRequired — 触发必填验证

```javascript
// 验证必填字段（KB900191201+）
var result = WfForm.verifyFormRequired(true, true);
// mustAddDetail: 是否必须添加明细行
// fieldRequired: 是否验证必填字段

// 获取第一个未填的必填字段
var emptyField = WfForm.getFirstRequiredEmptyField();
```

## 字段类型特定接口

### 浏览按钮相关

```javascript
// 扩展浏览按钮URL参数（追加查询条件）
WfForm.appendBrowserDataUrlParam("field110", {customSql: "status=1"});

// 获取浏览按钮显示值（非ID）
var showName = WfForm.getBrowserShowName("field110");       // 默认逗号分隔
var showName = WfForm.getBrowserShowName("field110", "/");  // 自定义分隔符

// 复写浏览按钮属性
WfForm.overrideBrowserProp("field110", {
    dataParams: {condition: "type=1"},  // 追加数据参数
    complete: function(data){ /* 选择完成回调 */ }
});
```

### 选择框相关

```javascript
// 移除选择框选项
WfForm.removeSelectOption("field110", ["1", "3"]);  // 移除选项值1和3

// 控制选择框可选范围（仅允许选这些）
WfForm.controlSelectOption("field110", ["0", "1", "2"]);

// 获取选择框显示值
var label = WfForm.getSelectShowName("field110");       // 默认逗号分隔
var label = WfForm.getSelectShowName("field110", "/");  // 自定义分隔符
```

### 日期范围控制

```javascript
// 限制日期可选范围（KB900190501+）
WfForm.controlDateRange("field110", "2025-01-01", "2025-12-31");
WfForm.controlDateRange("field110", "", "2025-12-31");  // 只限制上限
```

### 文本提示

```javascript
// 空值时显示灰色提示文字
WfForm.setTextFieldEmptyShowContent("field110", "请输入XXX");
```

### Radio 打印优化

```javascript
// Radio 字段打印时仅显示选中项文字（KB900190501+）
WfForm.controlRadioPrintText("110");
```

## 签字意见接口

```javascript
// 获取签字意见
var remark = WfForm.getSignRemark();

// 设置签字意见
WfForm.setSignRemark("同意", false, true);
// 参数：text=内容, isClear=是否先清空, isAfter=是否追加, callback=回调(可选)

// 扩展签字意见底部按钮
WfForm.appendSignEditorBottomBar([
    {
        name: "常用语1",
        onClick: function(){
            WfForm.setSignRemark("同意，请按流程执行", false, false);
        }
    },
    {
        name: "常用语2",
        onClick: function(){
            WfForm.setSignRemark("退回修改", true, false);
        }
    }
]);
```

## 注册自定义事件

### registerCheckEvent — 流程操作校验

在保存/提交/退回等操作前注册校验，**有回调=放行，无回调=阻断**：

```javascript
// 阻止提交（校验不通过）
WfForm.registerCheckEvent(WfForm.OPER_SUBMIT, function(callback){
    var val = WfForm.getFieldValue("field110");
    if(val === ""){
        WfForm.showMessage("请填写必填项", 2, 5);  // 2=警告
        return;  // 不调用 callback → 阻断操作
    }
    callback();  // 调用 callback → 放行
});

// 支持多个操作类型（逗号分隔）
WfForm.registerCheckEvent(WfForm.OPER_SAVE + "," + WfForm.OPER_SUBMIT, function(callback){
    // 校验逻辑
    callback();
});
```

**操作类型常量**：

| 常量 | 说明 |
|------|------|
| `WfForm.OPER_SAVE` | 保存 |
| `WfForm.OPER_SUBMIT` | 提交 |
| `WfForm.OPER_REJECT` | 退回 |
| `WfForm.OPER_FORWARD` | 转发 |
| `WfForm.OPER_TAKEBACK` | 取回 |
| `WfForm.OPER_DELETE` | 删除 |
| `WfForm.OPER_ADDROW` | 添加明细行 |
| `WfForm.OPER_DELROW` | 删除明细行 |
| `WfForm.OPER_PRINT` | 打印 |

### registerAction — 明细表操作事件

```javascript
// 添加明细行后触发
WfForm.registerAction(WfForm.ACTION_ADDROW + "1", function(index){
    // index = 新增行号
    console.log("添加了第" + index + "行");
});

// 删除明细行前触发
WfForm.registerAction(WfForm.ACTION_DELROW + "1", function(index){
    // index = 被删除行号
});

// 明细行编辑触发
WfForm.registerAction(WfForm.ACTION_EDITDETAILROW + "1", function(index){
    // index = 编辑行号
});

// 明细分页切换
WfForm.registerAction(WfForm.ACTION_SWITCHDETAILPAGING, function(){
    // 分页切换回调
});

// Tab布局切换
WfForm.registerAction(WfForm.ACTION_SWITCHTABLAYOUT, function(){
    // Tab切换回调
});
```

> **注意**：`+ "1"` 中的 `1` 是明细表序号（第几个明细表），从1开始。

## 常用开发场景示例

### 场景1：提交前校验明细行数据

```javascript
WfForm.registerCheckEvent(WfForm.OPER_SUBMIT, function(callback){
    var rowStr = WfForm.getDetailAllRowIndexStr("detail_1");
    if(rowStr === ""){
        WfForm.showMessage("请至少添加一行明细", 2, 5);
        return;
    }
    var rows = rowStr.split(",");
    for(var i = 0; i < rows.length; i++){
        var val = WfForm.getFieldValue("field110_" + rows[i]);
        if(val === ""){
            WfForm.showMessage("第" + (i+1) + "行必填项未填写", 2, 5);
            return;
        }
    }
    callback();
});
```

### 场景2：主表字段联动明细字段

```javascript
WfForm.bindFieldChangeEvent("field110", function(obj, id, value){
    if(!value) return;
    var rowStr = WfForm.getDetailAllRowIndexStr("detail_1");
    if(rowStr === "") return;
    var rows = rowStr.split(",");
    for(var i = 0; i < rows.length; i++){
        WfForm.changeFieldValue("field111_" + rows[i], {value: value});
    }
});
```

### 场景3：明细字段自动计算

```javascript
WfForm.bindDetailFieldChangeEvent("field110,field111", function(id, rowIndex, value){
    var price = parseFloat(WfForm.getFieldValue("field110_" + rowIndex)) || 0;
    var qty = parseFloat(WfForm.getFieldValue("field111_" + rowIndex)) || 0;
    var amount = price * qty;
    WfForm.changeFieldValue("field112_" + rowIndex, {value: amount.toString()});
});
```

### 场景4：流程提交后调用后端 Action

```javascript
WfForm.registerCheckEvent(WfForm.OPER_SUBMIT, function(callback){
    var requestId = WfForm.getBaseInfo().requestid;
    ecCom.WeaTools.callApi(
        '/api/esb/oa/execute?eventkey=XxxAction&params={"requestId":"' + requestId + '"}',
        'POST'
    ).then(function(data){
        if(data.code == '1'){
            callback();  // 后端校验通过，放行提交
        } else {
            WfForm.showMessage(data.msg || "校验失败", 2, 5);
        }
    }).catch(function(){
        WfForm.showMessage("后端校验异常", 2, 5);
    });
});
```

### 场景5：根据选择框值控制字段显隐

```javascript
WfForm.bindFieldChangeEvent("field110", function(obj, id, value){
    if(value === "1"){  // 选中"显示"
        WfForm.changeFieldAttr("field111", 2);  // 可编辑
        WfForm.changeFieldAttr("field111", 5);  // 先取消隐藏（需两次：先可编辑再取消隐藏）
    } else {
        WfForm.changeFieldAttr("field111", 4);  // 隐藏
    }
});
```

## E8 兼容接口（不推荐使用）

以下接口仅用于旧版本兼容，新开发不建议使用：

| 旧接口 | 替代方案 |
|--------|----------|
| `checkCustomize` | `WfForm.registerCheckEvent()` |
| `bindPropertyChange` | `WfForm.bindFieldChangeEvent()` |
| `_customAddFun` | `WfForm.registerAction(WfForm.ACTION_ADDROW)` |
| `_customDelFun` | `WfForm.registerAction(WfForm.ACTION_DELROW)` |
| `_writeBackData` | `WfForm.changeFieldValue()` |