# 建模前端按钮 JS 模板

> 建模前端最常用的联动模式：**前端按钮 JS → 调用后端 ESB Action → 返回结果前端处理**

所有 JS 代码在建模卡片/列表页面上下文中执行，通过 `ecCom.WeaTools.callApi` 或 `jQuery.ajax` 调用后端 ESB Action。

---

## 一、ESB Action 调用 URL 格式

```
/api/esb/oa/execute?eventkey={Action类名}&params={JSON参数}
```

- `eventkey`：ESB 配置的 Action 标识（通常为类名，如 `SendXxxEmailAction`）
- `params`：JSON 字符串，传递给 Action `execute(Map params)` 的参数

---

## 二、列表页按钮模板（ModeList + ModeForm 混合场景）

**适用场景**：建模列表页右键菜单按钮 / 列表页顶部操作按钮，需要获取选中行 ID 或当前卡片 ID。

```javascript
javascript:f();function f(){
    // ========== 1. 获取数据ID（优先列表选中，其次卡片URL） ==========
    var ids = ModeList.getCheckedID();
    if(ids == ''){
        var urlBillId = ModeForm.getCardUrlInfo().billid;
        if(urlBillId){
            ids = urlBillId;
        }
    }
    if(ids == ''){
        ModeList.showMessage('请选择至少一个！', 2, 5);
        return;
    }

    // ========== 2. 构建参数 ==========
    var currentUser = ModeForm.getCurrentUserInfo();
    var actionKey = 'XxxAction';  // ← 替换为实际 Action 类名
    var params = JSON.stringify({
        billids: ids,
        userid: currentUser.userid,
        // ↓ 添加其他业务参数
        param1: 'value1',
        param2: 'value2'
    });

    // ========== 3. 调用后端 ESB Action ==========
    ecCom.WeaLoadingGlobal.start();
    ecCom.WeaTools.callApi(
        '/api/esb/oa/execute?eventkey=' + actionKey + '&params=' + params,
        'POST'
    ).then(function (data) {
        ecCom.WeaLoadingGlobal.destroy();
        if(data.code == '100'){
            ModeList.showMessage('操作成功', 1, 3);
            ModeList.reloadTable();  // 刷新列表
        } else {
            ModeList.showMessage(data.msg || '操作失败', 2, 5);
        }
    }).catch(function (error) {
        ecCom.WeaLoadingGlobal.destroy();
        ModeList.showMessage('请求失败: ' + (error.code || error.message || '未知错误'), 2, 5);
    });
}
```

---

## 三、卡片页按钮模板（纯 ModeForm 场景）

**适用场景**：建模卡片页面内的按钮操作，基于当前卡片 billid。

```javascript
javascript:f();function f(){
    // ========== 1. 获取当前卡片信息 ==========
    var cardInfo = ModeForm.getCardUrlInfo();
    var billid = cardInfo.billid;
    if(!billid){
        ModeForm.showMessage('无法获取当前卡片ID', 2, 5);
        return;
    }

    // ========== 2. 构建参数 ==========
    var currentUser = ModeForm.getCurrentUserInfo();
    var actionKey = 'XxxAction';  // ← 替换为实际 Action 类名
    var params = JSON.stringify({
        billid: billid,
        userid: currentUser.userid,
        // ↓ 添加其他业务参数
        param1: 'value1'
    });

    // ========== 3. 调用后端 ESB Action ==========
    ecCom.WeaLoadingGlobal.start();
    ecCom.WeaTools.callApi(
        '/api/esb/oa/execute?eventkey=' + actionKey + '&params=' + params,
        'POST'
    ).then(function (data) {
        ecCom.WeaLoadingGlobal.destroy();
        if(data.code == '100'){
            ModeForm.showMessage('操作成功', 1, 3);
            ModeForm.reloadCard();  // 刷新卡片
        } else {
            ModeForm.showMessage(data.msg || '操作失败', 2, 5);
        }
    }).catch(function (error) {
        ecCom.WeaLoadingGlobal.destroy();
        ModeForm.showMessage('请求失败: ' + (error.code || error.message || '未知错误'), 2, 5);
    });
}
```

---

## 四、带确认框的按钮模板

**适用场景**：操作前需要用户确认（如删除、发送邮件、批量审批等）。

```javascript
javascript:f();function f(){
    // ========== 1. 获取数据ID ==========
    var ids = ModeList.getCheckedID();
    if(ids == ''){
        var urlBillId = ModeForm.getCardUrlInfo().billid;
        if(urlBillId){ ids = urlBillId; }
    }
    if(ids == ''){
        ModeList.showMessage('请选择至少一个！', 2, 5);
        return;
    }

    // ========== 2. 确认框 ==========
    ModeList.showConfirm('确认执行此操作？', function(){
        // 确认后执行
        var currentUser = ModeForm.getCurrentUserInfo();
        var actionKey = 'XxxAction';  // ← 替换为实际 Action 类名
        var params = JSON.stringify({
            billids: ids,
            userid: currentUser.userid
        });

        ecCom.WeaLoadingGlobal.start();
        ecCom.WeaTools.callApi(
            '/api/esb/oa/execute?eventkey=' + actionKey + '&params=' + params,
            'POST'
        ).then(function (data) {
            ecCom.WeaLoadingGlobal.destroy();
            if(data.code == '100'){
                ModeList.showMessage('操作成功', 1, 3);
                ModeList.reloadTable();
            } else {
                ModeList.showMessage(data.msg || '操作失败', 2, 5);
            }
        }).catch(function (error) {
            ecCom.WeaLoadingGlobal.destroy();
            ModeList.showMessage('请求失败: ' + (error.code || error.message || '未知错误'), 2, 5);
        });
    }, function(){
        // 取消，不做任何操作
    }, {
        title: '操作确认',
        okText: '确认执行',
        cancelText: '取消'
    });
}
```

---

## 五、带字段值读取的按钮模板

**适用场景**：按钮操作需要读取卡片表单字段值作为参数传给后端。

```javascript
javascript:f();function f(){
    // ========== 1. 获取当前卡片信息 + 字段值 ==========
    var cardInfo = ModeForm.getCardUrlInfo();
    var billid = cardInfo.billid;
    if(!billid){
        ModeForm.showMessage('无法获取当前卡片ID', 2, 5);
        return;
    }

    // 读取表单字段值
    var fieldVal1 = ModeForm.getFieldValue('field123');       // 主表字段
    var fieldVal2 = ModeForm.getFieldValue('field456_0');     // 明细表第0行

    // ========== 2. 构建参数 ==========
    var currentUser = ModeForm.getCurrentUserInfo();
    var actionKey = 'XxxAction';  // ← 替换为实际 Action 类名
    var params = JSON.stringify({
        billid: billid,
        userid: currentUser.userid,
        field1: fieldVal1,
        field2: fieldVal2
    });

    // ========== 3. 调用后端 ESB Action ==========
    ecCom.WeaLoadingGlobal.start();
    ecCom.WeaTools.callApi(
        '/api/esb/oa/execute?eventkey=' + actionKey + '&params=' + params,
        'POST'
    ).then(function (data) {
        ecCom.WeaLoadingGlobal.destroy();
        if(data.code == '100'){
            ModeForm.showMessage('操作成功', 1, 3);
            // 可选：回写字段值
            // ModeForm.changeFieldValue('field789', {value: data.data});
            ModeForm.reloadCard();
        } else {
            ModeForm.showMessage(data.msg || '操作失败', 2, 5);
        }
    }).catch(function (error) {
        ecCom.WeaLoadingGlobal.destroy();
        ModeForm.showMessage('请求失败: ' + (error.code || error.message || '未知错误'), 2, 5);
    });
}
```

---

## 六、jQuery.ajax 方式调用（兼容旧版/特殊场景）

**适用场景**：`ecCom.WeaTools.callApi` 不可用或需要更精细的请求控制时使用 jQuery.ajax。

```javascript
javascript:f();function f(){
    var ids = ModeList.getCheckedID();
    if(ids == ''){
        var urlBillId = ModeForm.getCardUrlInfo().billid;
        if(urlBillId){ ids = urlBillId; }
    }
    if(ids == ''){
        ModeList.showMessage('请选择至少一个！', 2, 5);
        return;
    }

    var currentUser = ModeForm.getCurrentUserInfo();
    var actionKey = 'XxxAction';  // ← 替换为实际 Action 类名

    ecCom.WeaLoadingGlobal.start();
    jQuery.ajax({
        url: '/api/esb/oa/execute',
        type: 'POST',
        data: {
            eventkey: actionKey,
            params: JSON.stringify({
                billids: ids,
                userid: currentUser.userid
            })
        },
        dataType: 'json',
        success: function(res) {
            ecCom.WeaLoadingGlobal.destroy();
            if(res.code == '100'){
                ModeList.showMessage('操作成功', 1, 3);
                ModeList.reloadTable();
            } else {
                ModeList.showMessage(res.msg || '操作失败', 2, 5);
            }
        },
        error: function(xhr, status, err) {
            ecCom.WeaLoadingGlobal.destroy();
            ModeList.showMessage('请求失败: ' + err, 2, 5);
        }
    });
}
```

---

## 七、模板使用要点

### 按钮代码配置位置

| 配置入口 | 说明 | 适用模板 |
|----------|------|----------|
| 建模设置 → 列表右键菜单 | 列表页右键菜单按钮 | 模板二、四、六 |
| 建模设置 → 卡片页面按钮 | 卡片页操作按钮 | 模板三、五 |
| 建模设置 → 表单模板代码块 | 表单内嵌入按钮逻辑 | 模板三、五 |

### 替换清单

生成代码时需替换以下占位符：

| 占位符 | 说明 | 示例 |
|--------|------|------|
| `XxxAction` | ESB Action 类名（eventkey） | `SendStainResultEmailAction` |
| `param1 / value1` | 业务参数名和值 | `yjfsr / currentUser.userid` |
| `field123 / field456` | 表单字段ID | `field110 / field222_0` |

### 返回值 code 对照

> **ESB 封装机制**：ESB 应用模块会在后端 Action 返回结果上再套一层。后端 Action 返回 `code="1"` → ESB 封装后前端接收 `code="100"`；后端返回 `code="0"` 或其他值 → 前端接收的 code 不等于 `"100"`。因此前端判断逻辑：`code == '100'` = 成功，否则 = 失败。

| 后端 Action 返回 | ESB 封装后前端接收 | 含义 | 前端处理 |
|-------------------|-------------------|------|----------|
| `"1"` | `"100"` | 成功 | showMessage 成功 + 刷新 |
| `"0"` | ≠ `"100"` | 失败 | showMessage 失败提示 |

### Loading 生命周期

```javascript
ecCom.WeaLoadingGlobal.start();    // 请求前：开始loading
// ... 请求处理 ...
ecCom.WeaLoadingGlobal.destroy();  // 请求后：销毁loading（无论成功失败）
```

> **注意**：`destroy()` 必须在 then 和 catch 两个分支中都调用，确保 loading 不会卡住。

### ID 获取策略（列表+卡片混合）

```javascript
// 优先级：列表选中 → 卡片URL → 提示用户选择
var ids = ModeList.getCheckedID();           // 列表页勾选的ID
if(ids == '') ids = ModeForm.getCardUrlInfo().billid;  // 卡片页当前ID
if(ids == '') { /* 提示选择 */ }
```

> 此策略确保按钮在列表页和卡片页都能正常工作。