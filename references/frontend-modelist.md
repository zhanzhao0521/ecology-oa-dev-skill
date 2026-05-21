# 建模列表 JS 开发（ModeList）

> 本文件从 SKILL.md 拆出，包含 ModeList API 完整文档。需要时由 SKILL.md 引用加载。

## 概述与开发方式

**ModeList 全局对象**：建模查询列表页面加载后自动注入 `window.ModeList`，提供列表数据获取、勾选控制、表格刷新、弹窗等接口。

**与 ModeForm 的区别**：
- `ModeList` 用于查询列表页面（表格展示），`ModeForm` 用于卡片/表单页面
- `ModeList` 独有接口：clearChecked、getCheckedID、getCheckedIDWithDetail、getCustomID、getCustomIdWithModeIDAndFormID、getFormID、getModeID、getTableDatas、getTableDatasWithSpan、getUnCheckedID、getUnCheckedIDWithDetail、reloadTable、reloadTableAll、setAllChecked、openCustomDialog、closeCustomDialog、getBatchEditDatas、getHighSearchDatas、getTopSearchDatas

## 勾选控制

### clearChecked — 清除选中checkbox

```javascript
ModeList.clearChecked();
```

### getCheckedID — 获取选中ID（主表数据ID，逗号分隔）

```javascript
var ids = ModeList.getCheckedID();  // "1,2,3"
```

### getCheckedIDWithDetail — 获取选中ID含明细值（主表ID_明细ID）

```javascript
var ids = ModeList.getCheckedIDWithDetail();  // "1_10,2_20"
```

### getUnCheckedID — 获取未选中ID

```javascript
var ids = ModeList.getUnCheckedID();  // "4,5"
```

### getUnCheckedIDWithDetail — 获取未选中ID含明细值

```javascript
var ids = ModeList.getUnCheckedIDWithDetail();  // "4_40,5_50"
```

### setAllChecked — 全选

```javascript
ModeList.setAllChecked();
```

## 列表信息

### getCustomID — 获取查询列表ID

```javascript
var customId = ModeList.getCustomID();
```

### getCustomIdWithModeIDAndFormID — 获取列表完整信息

```javascript
var info = ModeList.getCustomIdWithModeIDAndFormID();
// 返回: {customId, formId, modeId}
```

### getFormID — 获取表单ID

```javascript
var formId = ModeList.getFormID();  // 如 -163
```

### getModeID — 获取模块ID

```javascript
var modeId = ModeList.getModeID();  // 如 66
```

## 表格数据与刷新

### getTableDatas — 获取当页表格数据（不含span）

```javascript
var datas = ModeList.getTableDatas();  // JSON数组
```

### getTableDatasWithSpan — 获取当页表格数据（含span）

```javascript
var datas = ModeList.getTableDatasWithSpan();  // JSON数组，含合并单元格信息
```

### reloadTable — 重新加载表格

```javascript
ModeList.reloadTable();
```

### reloadTableAll — 重新加载表格（重新请求sessionkey，KB9002003稳定版+）

```javascript
ModeList.reloadTableAll();
```

## 消息与确认

### showMessage — 显示消息

```javascript
// 同 ModeForm.showMessage
ModeList.showMessage("操作成功", 1, 3);
```

### showConfirm — 显示确认框

```javascript
// 同 ModeForm.showConfirm
ModeList.showConfirm("确认删除吗？", function(){
    alert("删除成功");
});

// 带取消事件和自定义按钮名称
ModeList.showConfirm("是否需要技术协助？", function(){
    alert("确认");
}, function(){
    alert("取消");
}, {
    title: "信息确认",
    okText: "需要",
    cancelText: "不需要"
});
```

## 对话框与侧滑

### openCustomDialog — 打开自定义对话框

```javascript
// prop: {title, url, style:{width,height}, icon, iconBgcolor, iconFontColor}
// buttons: [{btnname, callfun}] — callfun为方法名，外部代码块方法加base.前缀
var buttons = [
    {btnname: '保存', callfun: 'saveDialog'},
    {btnname: '新建', callfun: 'base.add'},
    {btnname: '关闭', callfun: 'closeDialog'}
];
var prop = {
    title: '测试jsp',
    url: '/formmode/test.jsp',
    style: {width: 300, height: 600}
};
ModeList.openCustomDialog(prop, buttons);
```

**prop 重要属性**：

| 参数 | 说明 | 类型 | 必填 | 默认 |
|------|------|------|------|------|
| title | Dialog标题 | string | 是 | |
| url | 内嵌jsp页面 | string | 是 | |
| style | Dialog样式 | Object | 否 | |
| icon | 标题图标 | string | 否 | icon-coms-ModelingEngine |
| iconBgcolor | 图标背景色 | string | 否 | #96358a |
| iconFontColor | 标题颜色 | string | 否 | #fff |

### closeCustomDialog — 关闭自定义对话框

```javascript
// 在嵌入的外部页面中调用
parent.ModeForm.closeCustomDialog();
```

### slideOpenModal — 侧滑打开页面（KB900200101+）

```javascript
// bool: true=打开, false=关闭; percent: 页面宽度占比, 默认70
ModeList.slideOpenModal(true, '/spa/cube/index.html#/main/cube/card?billid=4&type=2&modeId=8888&formId=-1041&guid=card', 70);
```

## 查询与批量操作

### getBatchEditDatas — 获取批量修改的字段值（KB900200101+）

```javascript
var datas = ModeList.getBatchEditDatas();
```

### getHighSearchDatas — 获取当前查询条件的值（KB900200101+）

```javascript
var searchDatas = ModeList.getHighSearchDatas();
```

### getTopSearchDatas — 获取当前顶部快捷搜索条件的值（KB900200201+）

```javascript
var topSearchDatas = ModeList.getTopSearchDatas();
```