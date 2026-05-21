## 工作流程核心表结构

### workflow_addinoperate（出口附加规则或节点前后附加操作）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| operateorder | integer | 顺序 | 是 |  |  |
| isdisable | integer | 是否启用 | 是 |  |  |
| drawbackflag | integer | 退回触发 | 是 |  |  |
| id | integer | ID | 否 |  |  |
| objid | integer | 节点或出口id | 是 |  | 当isnode为1时为节点的id；当为0时为出口的id |
| isnode | integer | 是否为节点附加条件还是出口附加条件 | 是 |  | 1：节点 0：出口 |
| workflowid | integer | 工作流id | 是 |  |  |
| fieldid | integer | 操作要赋予的目标字段id | 是 |  |  |
| fieldop1id | integer | 第一操作字段id | 是 |  |  |
| fieldop2id | integer | 第二操作字段id | 是 |  |  |
| operation | integer | 操作类型 | 是 |  | 操作类型  1：+ 2：- 3：* 4：/ |
| customervalue | varchar2 | 自定义值 | 是 |  | type为0时，值为普通的附加操作设置  type为1时，值为附件上传,单文档，多文档的文档状态设置，如2，5等 type为2时，值为外部接口，如action.workflowtodoc |
| rules | integer | 附加规则 | 是 |  | 1：跳过周末 2：跳过公共假日 3：跳过周末且跳过公共假日 |
| type | integer | 操作类型 | 是 |  | 0：普通的附加操作设置  1：附件上传,单文档，多文档的文档状态设置 2：外部接口 |
| ispreadd | char | 是否节点前操作 | 是 |  | 1：是 0：否 |
| wftomodesetid | varchar2 | 未使用 | 是 |  |  |
| isnewsap | varchar2 | 是否新版SAP | 是 |  |  |
| wftofinancesetid | integer | 已作废 | 是 |  |  |
| istriggerreject | integer | 退回触发 | 是 |  |  |

### workflow_agent（代理设置信息）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| agentid | integer | 代理id | 否 |  |  |
| workflowid | integer | 工作流id | 是 |  |  |
| beagenterid | integer | 被代理人 | 是 |  |  |
| agenterid | integer | 代理人 | 是 |  |  |
| begindate | char | 代理开始日期 | 是 |  |  |
| begintime | char | 代理开始时间 | 是 |  |  |
| enddate | char | 代理结束日期 | 是 |  |  |
| endtime | char | 代理结束时间 | 是 |  |  |
| iscreateagenter | integer | 是否代理创建权限 | 是 |  |  |
| agenttype | char | 状态 | 是 |  | 1：有效 0：无效 |
| operatorid | integer | 设置人id | 是 |  |  |
| operatordate | char | 设置日期 | 是 |  |  |
| operatortime | char | 设置时间 | 是 |  |  |
| isset | char | 是否已经把待办事宜转给代理人 | 是 |  |  |
| ispending | char | 是否要把待办事宜转给代理人 | 是 |  |  |
| backdate | char | 收回代理日期 | 是 |  |  |
| backtime | char | 收回代理时间 | 是 |  |  |
| isproxydeal | varchar2 | 流转中的待办事宜 | 是 |  |  |
| iseditstartdate | varchar2 | 是否是初始化数据 | 是 |  | 1标示是 其他否 |
| iseditstarttime | varchar2 | 是否是初始化数据 | 是 |  | 1标示是 其他否 |
| iseditenddate | varchar2 | 是否是初始化数据 | 是 |  | 1标示是 其他否 |
| iseditendtime | varchar2 | 是否是初始化数据 | 是 |  | 1标示是 其他否 |
| agentstate | varchar2 | 代理状态 | 是 |  |  |

### workflow_agentconditionset（代理设置信息明细表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| agentid | integer | 代理id主键 | 是 |  |  |
| bagentuid | integer | 被代理人 | 是 |  |  |
| agentuid | integer | 代理人 | 是 |  |  |
| id | varchar2 | ID | 否 |  |  |
| agentid_bak | varchar2 | 未使用 | 是 |  |  |
| bagentuid_bak | varchar2 | 未使用 | 是 |  |  |
| agentuid_bak | varchar2 | 未使用 | 是 |  |  |
| conditionss | varchar2 | 条件值 | 是 |  |  |
| conditioncn | varchar2 | 条件名称 | 是 |  |  |
| conditionkeyid | varchar2 | 条件唯一值 | 是 |  | 关联关系 |
| begindate | varchar2 | 开始日期 | 是 |  |  |
| begintime | varchar2 | 开始时间 | 是 |  |  |
| enddate | varchar2 | 结束日期 | 是 |  |  |
| endtime | varchar2 | 结束时间 | 是 |  |  |
| workflowid | varchar2 | 工作流id | 是 |  |  |
| recoverstate | varchar2 | 是否重新代理 | 是 |  | 状态1 标示为需要重新代理 |
| iscreateagenter | varchar2 | 创建代理 | 是 |  |  |
| agenttype | varchar2 | 代理状态 | 是 |  | 状态1有效、否则无效 |
| isproxydeal | varchar2 | 流转中的是否代理 | 是 |  |  |
| ispendthing | varchar2 | 流转中的待办事宜 | 是 |  |  |
| operatorid | varchar2 | 操作人 | 是 |  |  |
| operatordate | varchar2 | 操作日期 | 是 |  |  |
| operatortime | varchar2 | 操作时间 | 是 |  |  |
| isset | varchar2 | 是否已经把待办事宜转给代理人 | 是 |  |  |
| backdate | varchar2 | 收回日期 | 是 |  |  |
| backtime | varchar2 | 收回时间 | 是 |  |  |
| agentconditionid | varchar2 | 后续使用 | 是 |  |  |
| agentbatch | varchar2 | 批次 | 是 |  |  |
| rulerelationship | varchar2 | 关联规则 | 是 |  |  |

### workflow_agentpersons（存放当前节点未操作的，并且是依次会签的操作人）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| requestid | integer | 请求id | 是 |  |  |
| receivedpersons | varchar2 | 依次会签的操作人id | 是 |  |  |
| groupdetailid | integer | 操作组实际i | 是 |  |  |
| coadjutants | varchar2 | 依次会签的协办人id | 是 |  |  |

### workflow_agenttemplate（流程代理模板设置表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | id | 否 |  |  |
| name | varchar2 | 名字 | 是 |  |  |
| beagenterid | integer | 被代理人id | 否 |  |  |
| agenterid | integer | 代理人id | 否 |  |  |
| userselect | varchar2 | userselect | 是 |  |  |
| rangeselect | char | rangeselect | 是 |  |  |
| workflowrange | varchar2 | 流程范围 | 是 |  |  |
| creater | integer | 创建人 | 是 |  |  |
| iscreateagenter | char | 是否代理创建 | 是 | 0 |  |
| isproxydeal | char | 是否代理明细 | 是 | 0 |  |
| ispending | char | 是否代理处理中的流程 | 是 | 0 |  |

### workflow_base（工作流基本信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| isshowsrc | varchar2 | 显示意见来源 | 是 |  |  |
| sendtomessagetype | char | 消息类型 | 是 |  |  |
| islockworkflow | char | 流程锁定 | 是 |  |  |
| limitvalue | varchar2 | 限制附件上传格式 | 是 |  |  |
| locknodes | varchar2 | 流程编辑锁定 | 是 |  |  |
| tracefieldid | integer | 痕迹正文字段 | 是 |  |  |
| tracesavesecid | integer | 痕迹正文保存目录 | 是 |  |  |
| tracecategorytype | char | 痕迹正文保存目录类型 | 是 |  |  |
| tracecategoryfieldid | integer | 痕迹正文保存目录字段ID | 是 |  |  |
| tracedocownertype | integer | 痕迹正文所有者类型 | 是 |  |  |
| tracedocownerfieldid | integer | 痕迹正文所有者字段 | 是 |  |  |
| tracedocowner | integer | 痕迹正文所有者 | 是 |  |  |
| titletemplate | clob | 标题模版 | 是 |  |  |
| freewftype | char | 自由流程的模式 | 是 |  | 1：简易模式，2：高级模式 |
| titleset | char | 自定义模式 | 是 |  | 0或空为默认模式 |
| isautoremark | char | 自动填写户最后一次手动操作的意见 | 是 |  |  |
| importreadonlyfield | char | 允许导入数据到只读字段 | 是 |  | 1：是　其他：否 |
| enablesignature | char | test | 是 |  |  |
| issmsremind | char | 是否开启短信提醒 | 是 |  |  |
| iswechatremind | char | 是否开启微信提醒 | 是 |  |  |
| isemailremind | char | 是否开启邮件提醒 | 是 |  |  |
| isdefaultsmsremind | char | 短信默认提醒 | 是 |  |  |
| isdefaultwechatremind | char | 微信默认提醒 | 是 |  |  |
| isdefaultemailremind | char | 邮件默认提醒 | 是 |  |  |
| isarchivenoremind | char | 归档节点不需提醒 | 是 |  |  |
| isccnoremind | char | 抄送人不需提醒 | 是 |  |  |
| ischosereminder | char | 由操作者选择提醒接收人 | 是 |  |  |
| alterremindnodestype | char | 允许修改提醒的节点类型 | 是 |  | 0：全部，1：选择 |
| alterremindnodes | varchar2 | 选择提醒的节点id，用“,”间隔 | 是 |  |  |
| submittype | integer | 批量提交启用节点 | 是 |  | 0:全部,1:选择 2：排除 |
| hrmconditionshowtype | char | 人力资源条件显示设置 | 是 |  |  |
| defaultnameruletype | char | 标题设置规则 | 是 | 0 |  |
| isreaffirm | char | test | 是 | 0 |  |
| isonlyoneautoapprove | char | 仅当后续节点操作者为本人一人时自动处理 | 是 |  |  |
| isopencommunication | integer | 是否启用相关交流 | 是 |  |  |
| isselectrejectnode | char | 退回时是否可选择退回节点 | 是 |  |  |
| forbidattdownload | integer | 禁止附件批量下载 | 是 | 0 |  |
| isimportdetail | char | 是否导入明细 | 是 |  |  |
| specialapproval | char | 是否特批件 | 是 |  | 1:是,0或其他:否 |
| frequency | integer | 次数 | 是 |  |  |
| cycle | char | 周期 | 是 |  |  |
| nosynfields | varchar2 | 不需同步字段 | 是 |  |  |
| isneeddelacc | varchar2 | 设置是否流程删除时相关的附件 | 是 |  |  |
| sapsource | varchar2 | sap数据源 | 是 |  |  |
| isfnacontrol | char | 是否需要预算控制 | 是 |  |  |
| fnanodeid | varchar2 | 预算节点id | 是 |  |  |
| fnadepartmentid | varchar2 | 预算部门id | 是 |  |  |
| smsalertstype | char | 设置短信提醒方式 | 是 |  |  |
| forwardreceivedef | char | 转发接收定义 | 是 |  |  |
| issavecheckform | char | 流程保存是否验证必填 | 是 |  | 0：否 1：是 |
| archivenomsgalert | char | 归档节点不需短信提醒 | 是 |  | 0：否 1：是 流程提醒改造前使用字段， |
| archivenomailalert | char | 归档节点不需邮件提醒 | 是 |  | 0：否 1：是 流程提醒改造前使用字段， |
| isfnabudgetwf | char | 是否是费控流程 | 是 |  |  |
| chatstype | integer | 是否微信提醒 | 是 |  | 流程提醒改造前使用字段， |
| chatsalerttype | integer | 微信提醒类型 | 是 |  | 流程提醒改造前使用字段， |
| notremindifarchived | integer | 归档节点不需微信提醒 | 是 |  | 流程提醒改造前使用字段， |
| isworkflowdoc | integer | 是否是公文流程 | 是 |  |  |
| version | integer | 版本号 | 是 |  |  |
| activeversionid | integer | 当前流程所属活动版本id | 是 |  |  |
| versiondescription | varchar2 | 版本介绍 | 是 |  |  |
| versioncreater | integer | 版本创建人 | 是 |  |  |
| dsporder | integer | 显示顺序 | 是 |  |  |
| fieldnotimport | varchar2 | 无需导入字段 | 是 |  |  |
| isfree | char | 是否是自由流程 | 是 | 0 |  |
| ecology_pinyin_search | varchar2 | 流程名称拼音缩写-用于快速搜索 | 是 |  |  |
| officaltype | integer | 公文类型 | 是 |  |  |
| custompage4emoble | varchar2 | 手机版用自定义页面 | 是 |  |  |
| isupdatetitle | integer | 是否修改过流程标题字段 | 是 | 1 | 0或者空：未修改过流程标题字段 1：修改了流程标题字段 |
| isshared | char | 是否允许共享 | 是 |  |  |
| isoverrb | char | 归档收回 | 是 |  |  |
| isoveriv | char | 归档干预 | 是 |  |  |
| showcharturl | varchar2 | 显示流程图 | 是 |  |  |
| isautoapprove | char | 自动批准 | 是 |  |  |
| isautocommit | char | 自动提交 | 是 |  |  |
| id | integer | ID | 否 |  |  |
| workflowname | varchar2 | 工作流名称 | 是 |  |  |
| workflowdesc | varchar2 | 工作流描述 | 是 |  |  |
| workflowtype | integer | 所属工作流种类 | 是 |  |  |
| securelevel | varchar2 | 安全级别 | 是 |  |  |
| formid | integer | 表单或单据id | 是 |  |  |
| userid | integer | 创建人id | 是 |  |  |
| isbill | char | 单据还是表单 | 是 |  | 0：表单1：单据 |
| iscust | integer | 是否为门户工作流 | 是 |  | 0：否 1：是 |
| helpdocid | integer | 工作流帮助文档id | 是 |  |  |
| isvalid | char | 是否有效 | 是 |  | 0：否 1：是 |
| needmark | char | 是否需要编号 | 是 |  | 0：否 1：是 |
| messagetype | integer | 否短信提醒 | 是 |  | 0：否 1：是 |
| multisubmit | integer | 是否批量提交 | 是 |  | 0：否 1：是 |
| defaultname | integer | 是否默认说明 | 是 |  | 0：否 1：是 |
| docpath | varchar2 | 附件上传目录名称 | 是 |  |  |
| subcompanyid | integer | 分部id | 是 |  |  |
| mailmessagetype | integer | 是否邮件提醒 | 是 |  | 0：否 1：是 |
| docrightbyoperator | integer | 是否跟随文档关联 | 是 |  | 0：否 1：是 |
| doccategory | varchar2 | 附件上传目录id | 是 |  |  |
| istemplate | char | 是否为流程模板 | 是 |  | 0：否 1：是 |
| templateid | integer | 流程引用模板id | 是 |  |  |
| catelogtype | integer | 附件上传目录类型 | 是 |  | 0：固定目录 1：选择目录 |
| selectedcatelog | integer | 所选择目录的对应的id | 是 |  |  |
| docrightbyhrmresource | integer | 是否按人力资源字段附权 | 是 |  | 默认为不启用 |
| needaffirmance | char | 是否需要提交确认 | 是 |  | 0：否 1：是 |
| isremarks | char | 是否允许已办及办结事宜转发 | 是 |  |  |
| isannexupload | char | 是否允许签字意见上传附件 | 是 |  |  |
| annexdoccategory | varchar2 | 流程签字意见附件文档目录 | 是 |  |  |
| isshowonreportinput | char | 是否数据中心输入表 | 是 | 0 | 0：否 1：是 |
| titlefieldid | integer | 标题字段id | 是 |  |  |
| keywordfieldid | integer | 主题词字段id | 是 |  |  |
| isshowchart | char | 提交流程后是否显示流程图 | 是 |  | 0：否 1：是 |
| orderbytype | char | 流程审批意见显示顺序 | 是 |  | 1：倒序；2：正序 |
| istridiffworkflow | char | 是否触发不同流程 | 是 |  | 0：否 1：是 |
| ismodifylog | char | 是否记录表单修改日志 | 是 | 0 | 0：否 1：是 |
| ifversion | char | 是否保留正文版本 | 是 |  | 0：否 1：是 |
| wfdocpath | varchar2 | 流程保存为文档的路径 | 是 |  |  |
| wfdocowner | varchar2 | 流程保存?槲?n的所有者 | 是 |  |  |
| isedit | char | 是否正在图形化编辑 | 是 |  |  |
| editor | integer | 当前编辑人 | 是 |  |  |
| editdate | char | 编辑日期 | 是 |  |  |
| edittime | char | 编辑时间 | 是 |  |  |
| showdelbuttonbyreject | char | 退回创建节点是否可删除 | 是 |  | 0：否 1：是 |
| showuploadtab | char | 是否显示上传附件tab | 是 |  | 0：否 1：是 |
| issigndoc | char | 是否允许签字意见关联文档 | 是 |  | 0：否 1：是 |
| showdoctab | char | 是否显示相关文档tab | 是 |  | 0：否 1：是 |
| issignworkflow | char | 是否允许签字意见关联流程 | 是 |  | 0：否 1：是 |
| showworkflowtab | char | 是否显示相关流程tab | 是 |  | 0：否 1：是 |
| candelacc | char | 是否允许删除附件 | 是 |  | 0：否 1：是 |
| isforwardrights | char | 是否允许转发人设置被转发人权限 | 是 |  | 0：否 1：是 |
| isimportwf | char | 新建时是否可导入流程 | 是 |  | 0：否 1：是 |
| isrejectremind | char | 退回是否提醒的 | 是 |  | 0：否 1：是 |
| ischangrejectnode | char | 退回人是否可设置提醒节点 | 是 |  | 0：否 1：是 |
| wfdocownertype | integer | 流程存为文档的文档所有者取值类型 | 是 |  | 1、指定人 2、取流程表单字段的值 |
| wfdocownerfieldid | integer | 流程存为文档的文档所有者 | 是 |  | 如果取值与流程表单字段的值，指定字段id |
| newdocpath | varchar2 | 流程中多文档字段 | 是 |  | 直接新建文档是可根据该属性指定的目录，直接到文档创建目录（格式主目录id/分目录id/子目录id） |
| keepsign | integer | 保持签字意见 | 是 |  |  |
| seccategoryid | integer | 子目录id | 是 |  |  |
| custompage | varchar2 | 自定义页面 | 是 |  |  |
| issignview | integer | 是否允许查看先关流程签字意见 | 是 |  |  |
| cus_titletemplate | clob | 列表显示标题-自定义格式 | 是 |  |  |
| reqLevelColorJson | varchar2 | 紧急程度-颜色代码信息 | 是 |  |  |
| docfiles | varchar2 | 流程存为文档，需要的附件 | 是 |  | 1、在线html 2、离线html 3、pdf |

### workflow_currentoperator（工作流请求节点操作人信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| isprocessing | char | 流程异步处理状态 | 是 |  |  |
| processuser | integer | 实际操作人 | 是 |  |  |
| autodate | varchar2 | 无 | 是 |  |  |
| autodatetime | varchar2 | 无 | 是 |  |  |
| isbereject | char | 是否退回 | 是 |  |  |
| isreject | char | 是否为退回前的节点操作人 | 是 |  | 用于分叉流转日志显示（1：是，0或其它：否） |
| needwfback | char | 需反馈 | 是 |  |  |
| lastisremark | char | 用于保存流程暂停、撤销时，流程操作者isremark的值 | 是 |  |  |
| isreminded_csh | char | 是否超时后提醒 | 是 |  |  |
| wfreminduser_csh | varchar2 | 流程超时后提醒用户 | 是 |  |  |
| wfusertypes_csh | varchar2 | 超时后的流程用户类型 | 是 |  |  |
| handleforwardid | integer | 用于保存流程转办记录id | 是 |  |  |
| takisremark | integer | 用于记录意见征询标识 | 是 |  | 2：是意见征询接收人 -2：是未回复前意见征询人状态 0：是回复后意见征询人状态 |
| lastreminddatetime | varchar2 | 用于记录上一次超时提醒的时间 | 是 |  | 格式： id_yyyy-mm-dd hh24:mi:ss 多个之间用半角逗号隔开 id为workflow_nodelinkovertime表id |
| requestid | integer | 请求id | 否 |  |  |
| userid | integer | 用户id | 是 |  |  |
| groupid | integer | 赋予每个操作人的标示，但是非会签会都一样是同一个值 | 是 |  |  |
| workflowid | integer | 工作流id | 是 |  |  |
| workflowtype | integer | 工作流类型 | 是 |  |  |
| isremark | char | 操作类型 | 是 |  | 0：未操作 1：转发 2：已操作 4：归档 5：超时 8：抄送(不需提交) 9：抄送(需提交) a: 意见征询 b: 回复 h: 转办 j: 转办提交 11:传阅  |
| usertype | integer | 用户类型 | 是 |  | 1、人力资源 2、客户 |
| nodeid | integer | 操作节点id | 是 |  |  |
| agentorbyagentid | integer | 代理记录 | 是 |  | 当前记录为被代理人记录时，显示代理人的id； 当前记录为代理人记录时，显示被代理人的id； 没有代理为-1 |
| agenttype | char | 代理操作 | 是 |  | 0：没有代理 1：当前记录是被代理人记录(isremak=2或=4)； 2：当前记录是代理人记录（isremak值取决于代理人是否已经操作） |
| showorder | integer | 操作人的显示顺序 | 是 |  | 从0开始 |
| receivedate | char | 接收到的日期 | 是 |  |  |
| receivetime | char | 接收到的时间 | 是 |  |  |
| viewtype | integer | 查看标志 | 是 |  | 0：接收到流程且未查看过，显示红色new标记； -1：查看过流程后又有新的未查看回复，显示黄色new标记； -2：已查看过流程，不显示任何new标记； |
| iscomplete | integer | 标记流程是否归档 | 是 |  | 0:未归档，1:归档 |
| islasttimes | integer | 操作人最后一次操作记录 | 是 |  | 0：操作人在流程中多次出现，且本条记录不是操作人最后一次操作所用的纪录； 1：操作人在流程中出现一次；或操作人在流程中多次出现，且本条记录是操作人最后一次操作所用的纪录； |
| id | integer | 自增长id字段 | 否 |  |  |
| operatedate | char | 操作日期 | 是 |  | 未查看时为空； 查看后记录第一次查看时间； 操作后记录操作时间； |
| operatetime | char | 操作时间 | 是 |  | 未查看时为空； 查看后记录第一次查看时间； 操作后记录操作时间； |
| groupdetailid | integer | 节点操作组里的操作人条件id | 是 |  |  |
| isreminded | char | 是否已经超时提醒过 | 是 |  | 1、已经超时提醒 |
| isprocessed | char | 是否已经超时处理过 | 是 |  | 1、自动流转 2：流转到指定对象 3：超时并未启用超时处理或自动流转失败 |
| wfreminduser | varchar2 | 工作流超时提醒人 | 是 |  |  |
| wfusertypes | varchar2 | 工作流超时提醒人类型 | 是 |  |  |
| preisremark | char | 改变前的isremark | 是 |  |  |
| overtime | varchar2 | 超时处理时间点 | 否 |  |  |
| overworktime | varchar2 | 接收时间到超时处理时间点相隔多少工作时间 | 否 |  |  |
| takId | integer | 意见征询的记录id | 否 |  |  |
| multiTakLevel | integer | 意见征询层级 | 否 |  | 0：一级征询， 1：二级征询，依次叠加 |
| isTakOut | char | 当前记录是否征询出去 | 否 |  | 1：当前记录已征询出去  0：未征询出去 |
| isInMultiTak | char | 是否处于多级征询状态 | 否 |  | 1：当前记录处于多级征询状态 0：未处于多级征询状态 |

### workflow_formbase（工作流表单信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | ID | 否 |  |  |
| formname | varchar2 | 表单名称 | 是 |  |  |
| formdesc | varchar2 | 表单描述 | 是 |  |  |
| securelevel | char | 安全级别 | 是 |  |  |
| userid | integer | 用户id | 是 |  |  |
| formhtmlcode | varchar2 | script 脚本 | 是 |  |  |
| formdate | char | 创建日期 | 是 |  |  |
| subcompanyid | integer | 子公司id | 是 |  |  |
| subcompanyid3 | integer | 子公司id3 | 是 |  |  |

### workflow_formdetailinfo（流程表单明细信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| formid | integer | 表单id | 是 |  |  |
| rowcalstr | varchar2 | 行规则 | 是 |  |  |
| colcalstr | varchar2 | 列规则 | 是 |  |  |
| maincalstr | varchar2 | 主规则 | 是 |  |  |

### workflow_formdict（工作流字段字典表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| fieldshowtypes | integer | 下拉开显示类型 | 是 |  |  |
| istemplate | char | 是否模板 | 是 |  |  |
| id | integer | ID | 否 |  |  |
| fieldname | varchar2 | 字段名称 | 是 |  | 数据库字段名 |
| fielddbtype | varchar2 | 字段数据库类型 | 是 |  |  |
| fieldhtmltype | char | 字段页面类型 | 是 |  | 1：单行文本框 2：多行文本框 3：浏览按钮 4：check框 5：选择框 |
| subcompanyid | integer | 子公司id | 是 |  |  |
| description | varchar2 | 描述 | 是 |  |  |
| textheight | integer | 文本高度 | 是 |  |  |
| childfieldid | integer | 子字段id | 是 |  |  |
| imgheight | integer | 图片高度 | 是 | (0) |  |
| imgwidth | integer | 图片宽度 | 是 | (0) |  |
| qfws | varchar2 | 小数点位数 | 是 |  |  |
| textheight_2 | varchar2 | 文本高度_2 | 是 |  |  |
| locatetype | char | 定位方式 | 是 |  | 1：手动，2自动 |

### workflow_formdictdetail（流程表单字典明细表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| istemplate | char | 模板 | 是 |  |  |
| fieldshowtypes | integer | 下拉框字段显示类型 | 是 |  |  |
| id | integer | ID | 是 |  |  |
| fieldname | varchar2 | 字段名称 | 是 |  |  |
| fielddbtype | varchar2 | 字段数据库类型 | 是 |  |  |
| fieldhtmltype | char | 字段html类型 | 是 |  |  |
| type | integer | 类型 | 是 |  |  |
| subcompanyid | integer | 子公司id | 是 |  |  |
| description | varchar2 | 描述信息 | 是 |  |  |
| textheight | integer | 文本高度 | 是 |  |  |
| childfieldid | integer | 子字段id | 是 |  |  |
| qfws | varchar2 | 小数位数 | 是 |  |  |
| textheight_2 | varchar2 | 文档高度_2 | 是 |  |  |
| imgwidth | integer | 图片宽度 | 是 |  |  |
| imgheight | integer | 图片高度 | 是 |  |  |

### workflow_formfield（工作流表单字段表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| formid | integer | 表单id | 否 |  |  |
| fieldid | integer | 字段id | 否 |  |  |
| fieldparameter | varchar2 | 字段显示参数 | 是 |  |  |
| needcheck | char | 是否需要 script检验 | 是 |  |  |
| checkscript | varchar2 | script 脚本代码 | 是 |  |  |
| ismultirows | char | 是否为多行显示 | 是 |  |  |
| fieldorder | integer | 显示顺序 | 是 |  |  |
| isdetail | char | 是否为明细字段 | 是 |  |  |
| groupid | integer | 组id | 是 |  |  |

### workflow_formmode（流程表单模板表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | ID | 否 |  |  |
| formid | integer | 表单id | 是 |  |  |
| isbill | varchar2 | 是否为单据 | 是 |  |  |
| isprint | varchar2 | 是否打印模板 | 是 |  |  |
| modename | varchar2 | 模式名称 | 是 |  |  |
| modedesc | clob | 模式描述 | 是 |  |  |

### workflow_formprop（流程表单属性表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| formid | integer | 表单id | 否 |  |  |
| objid | integer | 对象id | 是 |  |  |
| objtype | integer | 对象类型 | 是 |  |  |
| fieldid | integer | 字段id | 是 |  |  |
| isdetail | integer | 是否为明细字段 | 是 |  |  |
| ptx | integer | x方向位置（水平） | 是 |  |  |
| pty | integer | y方向位置（垂直） | 是 |  |  |
| width | integer | 宽度 | 是 |  |  |
| height | integer | 高度 | 是 |  |  |
| defvalue | varchar2 | 转换异常默认值 | 是 |  |  |
| attribute1 | varchar2 | 属性1 | 是 |  |  |
| attribute2 | varchar2 | 属性2 | 是 |  |  |

### workflow_formsignatureimglog（工作流表单签章图片日志对应表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | ID | 否 |  |  |
| requestlogid | integer | 日志id | 是 |  | 对应workflow_requestlog表的requestlogid |
| imagefileid | integer | 图片id | 是 |  | 对应imagefile表的imagefileid |

### workflow_formsignaturelog（工作流表单签章日志表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | ID | 否 |  |  |
| workflowrequestlogid | integer | 日志id | 是 |  | 对应workflow_requestlog表的requestlogid |
| fieldname | varchar2 | 控件名称 | 是 |  |  |
| markname | varchar2 | 印章名称 | 是 |  |  |
| username | varchar2 | 签名人 | 是 |  |  |
| datetime | varchar2 | 签章时间 | 是 |  |  |
| hostname | varchar2 | 客户端ip | 是 |  |  |
| markguid | varchar2 | 序列号 | 是 |  |  |

### workflow_formsignremark（工作流程表单签章记录表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | ID | 否 |  |  |
| requestlogid | integer | 日志id | 是 |  | 对应workflow_requestlog表的requestlogid |
| imagefileid | integer | 图片id | 是 |  |  |
| remark | clob | 表单签章数据 | 是 |  |  |

### workflow_formula（流程公式函数信息）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| desclabel | varchar2 | 多语言描述信息 | 是 |  | 函数的描述信息，多语言字段，如果为空则取description中的信息 |
| description | varchar2 | 描述信息 | 是 |  | 描述信息 |
| filename | varchar2 | 自定义函数文件名 | 是 |  | 自定义函数的函数内容存储在js文件中，此字段为所在js文件的文件名 |
| showorder | integer | 显示顺序 | 是 |  | 显示顺序 |
| id | integer | 主键编码 | 否 |  | 主键字段 |
| name | varchar2 | 函数名称 | 是 |  | 函数名称，使用函数时使用此名称 |
| type | integer | 函数类型 | 是 |  | 函数类型，对应workflow_formula_type表中的id字段 |
| isdef | integer | 是否是自定义函数 | 是 |  | 0：不是自定义函数，1：是自定义函数 |

### workflow_formula_db（流程公式数据库函数信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | 主键编码 | 是 |  | 自增长主键 |
| name | varchar2 | 函数名 | 是 |  | 函数名称 |
| desclabel | varchar2 | 多语言描述信息 | 是 |  | 函数的描述信息，多语言字段，如果为空则取description中的信息 |
| description | varchar2 | 描述信息 | 是 |  | 函数的描述信息 |
| sqlfororacle | clob | oracle数据库中的sql语句 | 是 |  | 函数对应的oracle数据库中的sql语句 |
| sqlforsqlserver | clob | sqlserver数据库中的sql语句 | 是 |  | 函数对应的sqlserver数据库中的sql语句 |
| sqlformysql | clob | mysql数据库中的sql语句 | 是 |  | 函数对应的mysql数据库中的sql语句 |
| paramcount | integer | 参数个数 | 是 |  | 函数的参数个数 |
| resulttype | varchar2 | 返回结果类型 | 是 |  | 函数的返回结果类型 |
| showorder | integer | 显示顺序 | 是 |  | 函数的显示顺序 |

### workflow_formula_trigger（流程公式函数触发信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| showorder | integer | 显示顺序 | 是 |  | 显示顺序 |
| id | integer | 主键编码 | 是 |  | 主键 |
| actionname | varchar2 | 触发动作名称 | 是 |  | 触发动作名称，多语言字段 |
| description | varchar2 | 描述信息 | 是 |  | 描述信息，便于查看数据库数据时知道当前数据行是什么触发动作，代码执行中没有用到 |
| event | varchar2 | 动作事件 | 是 |  | 执行动作时，依据此字段判断所选择的动作 |
| type | varchar2 | 类型 | 是 |  | 触发类型，包含component：单元格、'window'：窗口事件、'process'：流程相关事件 |

### workflow_formula_type（流程公式函数类型）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | 主键编码 | 是 |  | 主键 |
| languageid | integer | 多语言描述信息 | 是 |  | 函数描述的多语言字段信息 |
| description | varchar2 | 描述信息 | 是 |  | 描述信息 |
| showorder | integer | 显示顺序 | 是 |  | 函数类型的显示顺序 |

### workflow_nodebase（工作流节点基本信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| drawstyle | varchar2 | 流程图样式 | 是 |  |  |
| id | integer | ID | 否 |  |  |
| nodename | varchar2 | 节点名称 | 是 |  |  |
| isstart | char | 当前节点是否为创建节点 | 是 |  | 0：否，1：是 |
| isreject | char | 当前节点是否可以退回 | 是 |  | 0：否，1：是 |
| isreopen | char | 是否重新打开 | 是 |  |  |
| isend | char | 是否为归档节点 | 是 |  | 0：否，1：是 |
| drawxpos | integer | 节点图形显示横坐标 | 是 |  |  |
| drawypos | integer | 节点图形显示纵坐标 | 是 |  |  |
| totalgroups | integer | 当前节点操作者组总数 | 是 |  |  |
| nodeattribute | char | 节点属性 | 是 |  | 0：一般 1：分叉起始点 2：分叉中间点 3：通过分支数合并 4：指定通过分支合并  |
| passnum | integer | 通过分支数 | 是 |  |  |
| isfreenode | char | 自定义节点 | 是 |  |  |
| floworder | integer | 流转顺序 | 是 |  |  |
| signtype | char | 会签类型 | 是 |  | 0：非会签 1：会签 2：逐个处理  |
| operators_1 | varchar2 | 无 | 是 |  |  |
| requestid | integer | 请求id | 是 |  |  |
| startnodeid | integer | 开始节点id | 是 |  |  |
| operators | long | 操作人 | 是 |  |  |
| ecology_pinyin_search | varchar2 | ecology拼音搜索 | 是 |  |  |

### workflow_nodeform（工作流节点字段表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| isalonerow | char | 独占一行 | 是 |  |  |
| isorder | integer | 是否排序字段 | 是 |  |  |
| ordertype | integer | 排序类型 | 是 |  | 0：升序,1：降序 |
| orderindex | integer | 排序字段顺序 | 是 |  |  |
| nodeid | integer | 的 | 是 |  |  |
| fieldid | integer | 字段id | 是 |  |  |
| isview | char | 当前节点字段是否可见 | 是 |  | 0：否,1：是 |
| isedit | char | 当前节点字段是否可编辑 | 是 |  | 0：否,1：是 |
| ismandatory | char | 当前节点字段是否必须输入 | 是 |  | 0：否,1：是 |
| orderid | number | 自定义页面排序id | 是 |  |  |
| isonlyshow | char | 字段禁止手工编辑 | 是 |  | 0:否，1：是 |

### workflow_nodeform_form（模板字段属性信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| formid | integer | 表单id | 是 |  |  |
| isbill | integer | 是否是单据 | 是 |  |  |
| fieldid | integer | 字段id | 是 |  |  |
| isview | char | 是否可查看 | 是 |  |  |
| isedit | char | 是否可编辑 | 是 |  |  |
| ismandatory | char | 是否必填 | 是 |  |  |
| orderid | number | 顺序 | 是 |  |  |
| isalonerow | char | 是否单行显示 | 是 |  |  |
| isonlyshow | char | 禁止手工编辑 | 是 |  | 0:否，1：是 |

### workflow_nodeformgroup（流程节点明细字段属性设置）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| nodeid | integer | 节点id | 是 |  |  |
| groupid | integer | 组id | 是 |  |  |
| isadd | char | 是否允许新增明细 | 是 |  |  |
| isedit | char | 是否允许修改已有明细 | 是 |  |  |
| isdelete | char | 是否允许删除已有明细 | 是 |  |  |
| ishidenull | char | 是否是否打印空明细 | 是 |  |  |
| isdefault | char | 是否新增默认空明细 | 是 |  |  |
| isneed | char | 必须新增明细 | 是 |  |  |
| isopensapmul | char | 是否开启sap集成多选浏览按钮 | 是 |  |  |
| defaultrows | integer | 默认行数 | 是 | 0 |  |
| isprintserial | char | 是否连续打印 | 是 |  |  |
| allowscroll | char | 是否允许滚动 | 是 |  |  |
| iscopy | char | 是否允许复制明细 | 是 |  | 1、允许复制 |
| isorder | integer | 是否排序 | 是 |  | 1、允许排序 |
| ordertype | integer | 排序类型 | 是 |  | 升序，降序 |
| orderindex | integer | 排序字段间顺序 | 是 |  | 所有参与排序字段，字段间的顺序 |
| mergefields | varchar2 | 合并显示字段 | 是 |  | 相邻行字段只读合并显示字段 |
| isopenpaging | char | 是否开启明细分页 | 是 |  | 1：开启明细分页 |

### workflow_nodeformgroup_form（流程节点明细字段属性设置）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| formid | integer | 表单id | 是 |  |  |
| isbill | integer | 是否是单据 | 是 |  |  |
| groupid | integer | 组id | 是 |  |  |
| isadd | char | 是否允许新增已有明细 | 是 |  |  |
| isedit | char | 是否允许修改已有明细 | 是 |  |  |
| isdelete | char | 是否允许删除已有明细 | 是 |  |  |
| ishidenull | char | 是否打印空明细 | 是 |  |  |
| isdefault | char | 是否新增默认空明细 | 是 |  |  |
| isneed | char | 必须新增明细 | 是 |  |  |
| isopensapmul | char | 是否开启sap集成多选按钮 | 是 |  |  |
| defaultrows | integer | 默认行数 | 是 | 0 |  |
| isprintserial | char | 是否连续打印 | 是 |  |  |
| allowscroll | char | 是否允许滚动 | 是 |  |  |

### workflow_nodelink（工作流节点出口信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| drawstyle | varchar2 | 新版流程图的样式 | 是 |  |  |
| e9points | varchar2 | e9出口方向 | 是 |  |  |
| id | integer | ID | 否 |  |  |
| workflowid | integer | 工作流id | 是 |  |  |
| nodeid | integer | 节点id | 是 |  |  |
| isreject | char | 节点是否可退回 | 是 |  | 0：否，1：是 |
| linkname | varchar2 | 出口名称 | 是 |  |  |
| destnodeid | integer | 目标节点id | 是 |  |  |
| directionfrom | integer | 节点连线图形显示起点 | 是 |  |  |
| directionto | integer | 节点连线图形显示终点 | 是 |  |  |
| x1 | integer | 节点连线图形显示横坐标1 | 是 |  |  |
| y1 | integer | 节点连线图形显示纵坐标1 | 是 |  |  |
| x2 | integer | 节点连线图形显示横坐标2 | 是 |  |  |
| y2 | integer | 节点连线图形显示纵坐标2 | 是 |  |  |
| x3 | integer | 节点连线图形显示横坐标3 | 是 |  |  |
| y3 | integer | 节点连线图形显示纵坐标3 | 是 |  |  |
| x4 | integer | 节点连线图形显示横坐标4 | 是 |  |  |
| y4 | integer | 节点连线图形显示纵坐标4 | 是 |  |  |
| x5 | integer | 节点连线图形显示横坐标5 | 是 |  |  |
| y5 | integer | 节点连线图形显示纵坐标5 | 是 |  |  |
| nodepasstime | float | 节点超时时间（小时） | 是 |  |  |
| nodepasshour | integer | 节点超时小时 | 是 |  |  |
| nodepassminute | integer | 节点超时分钟 | 是 |  |  |
| isremind | char | 是否超时提醒 | 是 |  |  |
| remindhour | integer | 提前提醒小时 | 是 |  |  |
| remindminute | integer | 提前提醒分钟 | 是 |  |  |
| flowremind | char | 工作流提醒 | 是 |  |  |
| msgremind | char | 短信提醒 | 是 |  |  |
| mailremind | char | 邮件提醒 | 是 |  |  |
| isnodeoperator | char | 提醒本节点操作人 | 是 |  |  |
| iscreater | char | 提醒创建人 | 是 |  |  |
| ismanager | char | 提醒本节点操作人经理 | 是 |  |  |
| isother | char | 提醒指定对象 | 是 |  |  |
| remindobjectids | varchar2 | 提醒的指定对象 | 是 |  |  |
| isautoflow | char | 是否超时处理 | 是 |  |  |
| flownextoperator | char | 自动流转至下一操作人 | 是 |  |  |
| flowobjectids | varchar2 | 指定干预对象 | 是 |  |  |
| isbulidcode | char | 是否生成编号 | 是 |  | 1：是，0或其它：否 |
| ismustpass | char | 是否必须通过 | 是 |  | 1：是，0或其它：否 |
| tipsinfo | varchar2 | 出口提示信息 | 是 |  |  |
| processoropinion | varchar2 | 处理意见 | 是 |  | 流程超时显示的签字意见 |
| wfrequestid | integer | 请求id | 是 |  | 用户前端设置超时时使用 |
| condition | clob | 出口条件 | 是 | empty_clob() |  |
| conditioncn | clob | 出口条件，显示用 | 是 | empty_clob() |  |
| startdirection | integer | 出口起点方向 | 是 |  |  |
| enddirection | integer | 出口结束方向 | 是 |  |  |
| points | varchar2 | 出口结束方向 | 是 |  |  |
| datefield | varchar2 | 日期字段 | 是 |  |  |
| timefield | varchar2 | 时间字段 | 是 |  |  |
| customworkflowid | integer | 消息提醒中心 | 是 |  |  |
| flowobjectreject | varchar2 | 退回至目标节点 | 是 |  |  |
| flowobjectsubmit | varchar2 | 提交至目标节点 | 是 |  |  |
| isremind_csh | char | 超时后提醒 | 是 |  |  |
| remindhour_csh | integer | 超时后提交小时 | 是 |  |  |
| remindminute_csh | integer | 超时后提醒分钟 | 是 |  |  |
| flowremind_csh | char | 超时后流程提醒 | 是 |  |  |
| msgremind_csh | char | 超时后短信提醒 | 是 |  |  |
| mailremind_csh | char | 超时后邮件提醒 | 是 |  |  |
| isnodeoperator_csh | char | 超时后提醒节点操作者 | 是 |  |  |
| iscreater_csh | char | 超时后提交创建人 | 是 |  |  |
| ismanager_csh | char | 超时后提醒节点操作者经理 | 是 |  |  |
| isother_csh | char | 提醒指定对象 | 是 |  |  |
| remindobjectids_csh | varchar2 | 提醒的指定对象 | 是 |  |  |
| selectnodepass | integer | 选择经过的节点 | 是 |  |  |
| customworkflowid_csh | integer | 触发工作流 | 是 |  |  |
| infocentreremind | char | 消息中心提醒 | 是 |  |  |
| infocentreremind_csh | char | 消息中心提醒 | 是 |  |  |
| chatsremind | char | 微信提醒 | 是 |  |  |
| linkorder | integer | 连接顺序 | 是 |  |  |
| newrule | varchar2 | 新规则 | 是 |  |  |
| ecology_pinyin_search | varchar2 | ecology_拼音_搜索 | 是 |  |  |
| chatsremind_csh | char | 微信提醒 | 是 |  |  |
| rulerelationship | char | 规则间关系 | 是 |  | 1：and,2：or |

### workflow_nodelinkotfield（工作流节点出口超时自定义流程提醒字段赋值设置表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | ID | 否 |  |  |
| overtimeid | integer | 超时提醒设置id | 是 |  |  |
| tofieldid | integer | 赋值字段id | 是 |  |  |
| tofieldname | varchar2 | 赋值字段名 | 是 |  |  |
| tofieldgroupid | integer | 赋值字段所属表 | 是 |  | -1：系统字段，0：主字段。大于0：表示对应第几个明细的字段 |
| fromfieldid | integer | 取值字段id | 是 |  |  |

### workflow_nodelinkovertime（工作流节点出口超时提醒信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | ID | 否 |  |  |
| linkid | integer | 出口id | 是 |  |  |
| workflowid | integer | 工作流id | 是 |  |  |
| remindname | varchar2 | 提醒名称 | 是 |  |  |
| remindtype | integer | 提醒类型 | 是 |  | 0：超时前提醒，1：超时后提醒 |
| remindhour | integer | 提醒小时 | 是 |  |  |
| remindminute | integer | 提醒分钟 | 是 |  |  |
| repeatremind | integer | 重复提醒 | 是 |  | 1：是，其他：不是 |
| repeathour | integer | 重复提醒小时 | 是 |  |  |
| repeatminute | integer | 重复提醒分钟 | 是 |  |  |
| flowremind | char | 信息中心提醒 | 是 |  |  |
| msgremind | char | 短信提醒 | 是 |  |  |
| mailremind | char | 邮件提醒 | 是 |  |  |
| chatsremind | char | 微信提醒 | 是 |  |  |
| infocentreremind | char | 自定义流程提醒 | 是 |  |  |
| customworkflowid | integer | 自定义提醒流程 | 是 |  |  |
| isnodeoperator | char | 提醒本节点操作人 | 是 |  |  |
| iscreater | char | 提醒创建人 | 是 |  |  |
| ismanager | char | 提醒本节点操作人经理 | 是 |  |  |
| isother | char | 提醒指定对象 | 是 |  |  |
| remindobjectids | varchar2 | 提醒的指定对象 | 是 |  |  |

### workflow_requestbase（工作流请求基本信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| totalgroups | integer | 总共需要的操作者组数 | 是 |  |  |
| requestname | varchar2 | 请求名称 | 是 |  |  |
| creater | integer | 创建人 | 是 |  |  |
| createdate | char | 创建日期 | 是 |  |  |
| createtime | char | 创建时间 | 是 |  |  |
| lastoperator | integer | 最后操作者id | 是 |  |  |
| lastoperatedate | char | 最后操作日期 | 是 |  |  |
| lastoperatetime | char | 最后操作时间 | 是 |  |  |
| deleted | integer | 是否删除 | 是 | 0 | 0：是 |
| creatertype | integer | 创建人类型 | 是 | 0 | 1：人力资源，2：客户 |
| lastoperatortype | integer | 最后操作者类型 | 是 | 0 | 1：人力资源，2：客户 |
| nodepasstime | float | 节点超时时间 | 是 | -1 | 小时 |
| nodelefttime | float | 节点处理剩余时间 | 是 | -1 | 小时 |
| docids | varchar2 | 相关文档 | 是 |  |  |
| crmids | varchar2 | 相关客户 | 是 |  |  |
| hrmids_temp | varchar2 | temp | 是 |  |  |
| prjids | varchar2 | 相关项目 | 是 |  |  |
| cptids | varchar2 | 相关资产 | 是 |  |  |
| requestlevel | integer | 请求级别 | 是 | 0 | 0：正常 1：重要 2：紧急 |
| requestmark | varchar2 | 请求说明 | 是 |  |  |
| messagetype | integer | 消息提醒 | 是 |  |  |
| mainrequestid | integer | 主流程的请求id | 是 |  |  |
| currentstatus | integer | 保存流程暂停、撤销时流程状态 | 是 |  | 0为暂停，1为撤销 |
| laststatus | varchar2 | 用于保存流程暂停、撤销时，流程status的值 | 是 |  |  |
| ismultiprint | integer | 是否已批量打印 | 是 | 0 | 1：已经批量打印，0或其他：未批量打印 |
| chatstype | integer | 微信提醒 | 是 |  |  |
| ecology_pinyin_search | varchar2 | ecology_拼音_搜索 | 是 |  |  |
| hrmids | clob | 相关人力资源 | 是 |  |  |
| requestnamenew | varchar2 | 带标题字段的请求标题 | 是 |  |  |
| formsignaturemd5 | varchar2 | 表单数据串加密字段 | 是 |  |  |
| dataaggregated | char | 子流程是否归档汇总状态 | 是 |  |  |
| requestid | integer | 请求id | 否 |  |  |
| workflowid | integer | 工作流id | 是 |  |  |
| lastnodeid | integer | 最后操作节点id | 是 |  |  |
| lastnodetype | char | 最后操作节点类型 | 是 |  |  |
| currentnodeid | integer | 当前节点id | 是 |  |  |
| currentnodetype | char | 当前节点类型 | 是 |  | 0：创建，1：批准，2：提交，3：归档 |
| status | varchar2 | 请求状态 | 是 |  |  |
| passedgroups | integer | 已经通过的操作者组数 | 是 |  |  |
| seclevel | varchar2 | 流程密级 | 是 |  | 对应人力资源ResourceClassification表中的secLevel |
| remindTypes | varchar2 | 流程提醒方式 | 是 |  | 0：短信提醒；2：邮件提醒， |

### workflow_requestbase_dellog（流程删除记录表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| isvalid | char | 是否有效 | 是 |  |  |
| requestid | integer | 请求id | 否 |  |  |
| workflowid | integer | 流程id | 是 |  |  |
| lastnodeid | integer | 最后操作节点id | 是 |  |  |
| lastnodetype | char | 最后操作节点类型 | 是 |  |  |
| currentnodeid | integer | 当前节点id | 是 |  |  |
| currentnodetype | char | 当前节点类型 | 是 |  |  |
| status | varchar2 | 请求状态 | 是 |  |  |
| passedgroups | integer | 已经通过的操作者组数 | 是 |  |  |
| totalgroups | integer | 总共需要的操作者组数 | 是 |  |  |
| requestname | varchar2 | 请求名称 | 是 |  |  |
| creater | integer | 创建人 | 是 |  |  |
| createdate | char | 创建日期 | 是 |  |  |
| createtime | char | 创建时间 | 是 |  |  |
| lastoperator | integer | 最后操作人 | 是 |  |  |
| lastoperatedate | char | 最后操作日期 | 是 |  |  |
| lastoperatetime | char | 最后操作时间 | 是 |  |  |
| deleted | integer | 是否测试状态 | 是 |  |  |
| creatertype | integer | 创建人类型 | 是 |  |  |
| lastoperatortype | integer | 最后操作者类型 | 是 |  |  |
| nodepasstime | float | 节点超时时间 | 是 |  |  |
| nodelefttime | float | 节点处理剩余时间 | 是 |  |  |
| docids | varchar2 | 相关文档 | 是 |  |  |
| crmids | varchar2 | 相关客户 | 是 |  |  |
| hrmids_temp | varchar2 | 相关人力资源 | 是 |  |  |
| prjids | varchar2 | 相关项目 | 是 |  |  |
| cptids | varchar2 | 相关资产 | 是 |  |  |
| requestlevel | integer | 请求级别 | 是 |  |  |
| requestmark | varchar2 | 流程编号 | 是 |  |  |
| messagetype | integer | 消息提醒 | 是 |  |  |
| mainrequestid | integer | 主流程的请求id | 是 |  |  |
| currentstatus | integer | 保存流程暂停、撤销时流程状态 | 是 |  |  |
| laststatus | varchar2 | 用于保存流程暂停、撤销时，流程status的值 | 是 |  |  |
| ismultiprint | integer | 是否已批量打印 | 是 |  |  |
| chatstype | integer | 微信提醒 | 是 |  |  |
| ecology_pinyin_search | varchar2 | ecology_拼音_搜索 | 是 |  |  |
| hrmids | clob | 相关人力资源 | 是 |  |  |
| requestnamenew | varchar2 | 流程标题 | 是 |  | 带后标题 |
| formsignaturemd5 | varchar2 | 格式签名 | 是 |  |  |
| dataaggregated | char | 子流程归档汇总标记 | 是 |  |  |
| secLevel | varchar2 | 流程密级 | 是 |  | 对应人力资源ResourceClassification表中的seclevel |


## 表单建模核心表结构

### mode_exportexcelset（导出excel设置表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| customid | integer | 查询列表id | 否 |  |  |
| iscustomstyle | char | 是否自定义导出样式 | 是 |  |  |
| isgroupexport | char | 是否分组导出 | 是 |  |  |
| isexportfield | char | 是否自定义导出字段 | 是 |  |  |
| lastoperator | integer | 操作者id | 是 |  |  |
| operatedate | varchar2 | 操作日期 | 是 |  |  |
| operatetime | varchar2 | 操作时间 | 是 |  |  |
| isexpcard | integer | 批量导出文件 | 是 |  |  |
| isexplist | integer | 导出列表 | 是 |  |  |
| exptranspath | varchar2 | 导出字段转换接口路径 | 否 |  |  |
| expcardname | varchar2 | 文件导出名称 | 否 |  |  |
| isexpcardname | integer | 是否前端修改 | 否 |  |  |

### mode_newserialnum（单独流水号信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | 主键id | 否 |  |  |
| codemainid | integer | 编码id | 是 |  | 编码id，对应modecode表中id |
| condition | varchar2 | 匹配条件 | 是 |  |  |
| num | integer | 当前流水号 | 是 |  | 流水号的值 |

### mode_selectitempage（公共选择项信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | 主键id | 否 |  |  |
| selectitemname | varchar2 | 选择项名称 | 是 |  |  |
| selectitemdesc | varchar2 | 选择项描述 | 是 |  |  |
| creater | integer | 创建人 | 是 |  |  |
| createdate | varchar2 | 创建日期 | 是 |  |  |
| createtime | varchar2 | 创建时间 | 是 |  |  |
| appid | integer | 应用id | 是 |  |  |
| uuid | varchar2 | 32位id | 是 |  |  |
| operatetime | varchar2 | 操作时间 | 是 |  |  |
| formids | varchar2 | 关系表单 | 是 |  | 使用到的表单id |

### mode_selectitempagedetail（公共选择项明细表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | 主键id | 否 |  |  |
| mainid | integer | 主表id | 否 |  |  |
| name | varchar2 | 名称 | 是 |  |  |
| disorder | number | 排序 | 是 |  |  |
| defaultvalue | varchar2 | 默认值 | 是 |  |  |
| pathcategory | varchar2 | 存放目录 | 是 |  |  |
| maincategory | varchar2 | 主目录 | 是 |  |  |
| isaccordtosubcom | integer | 与分部一致 | 是 |  |  |
| pid | integer | 父id | 是 |  |  |
| statelev | integer | 选择框的值 | 是 |  |  |
| cancel | integer | 是否取消 | 是 |  | 0--否，1--是 |
| uuid | varchar2 | 32位id | 是 |  |  |
| name1 | varchar2 | 名称1 | 是 |  |  |
| name2 | varchar2 | 名称2 | 是 |  |  |

### mode_templateinfo（查询模板信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | 主键id | 否 |  |  |
| customid | integer | 查询页id | 是 |  | 查询的id |
| templatename | varchar2 | 模板名称 | 是 |  | 模板名称 |
| templatetype | char | 模板类型 | 是 |  | 模板类型 |
| displayorder | integer | 排序 | 是 |  | 用于查询模板排序 |
| isdefault | integer | 是否默认 | 是 |  |  |
| createrid | integer | 创建者 | 是 |  | 创建者 |
| createdate | varchar2 | 创建时间 | 是 |  | 创建时间 |
| sourcetype | char | 来源类型 | 是 |  | 来源类型 |

### mode_triggerworkflowset（数据审批基本信息）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| triggername | varchar2 | 名称 | 是 |  |  |
| triggeroperation | varchar2 | 操作类型 | 是 |  | 保存/提交 |
| isenable | varchar2 | 是否开启 | 是 |  |  |
| conditiontype | integer | 条件类型 | 是 |  | 1.字段类型sql 2.自定义sql类型 |
| uuid | varchar2 | uuid | 是 |  |  |
| setdesc | varchar2 | 描述 | 是 |  |  |
| id | integer | ID | 否 |  |  |
| modeid | integer | 模块名称 | 是 |  | 模块id，对应modeinfo表的id |
| workflowid | integer | 被触发流程类型 | 是 |  | 工作流程id，对应workflow_base中的id，只有自定义的新表单的流程才能作为被触发的流程 |
| wfcreater | integer | 被触发流程创建人 | 是 |  | 被触发流程创建人 1:模块当前操作人 2:模块创建人 3:模块人力资源相关字段 |
| wfcreaterfieldid | integer | 模块人力资源相关字段 | 是 |  | 被触发流程创建人，从表单建模字段中取值时对应的字段id，对应workflow_billfield表的id |
| successwriteback | varchar2 | 流程触发成功回写 | 是 |  | 触发审批流成功或者失败的时候，可以设置回写值，用来修改当前模块某些主字段的值，比如:a="2"，  如果要修改多个字段的值，请用","将多个字段的值隔开，比如a="2",b="3",c="abc"，  其中a,b,c是指表单中数据库字段名。 |
| failwriteback | varchar2 | 流程触发失败回写 | 是 |  | 同上 |
| showcondition | clob | 流程触发条件 | 是 |  | 流程触发条件sql |
| showconditioncn | clob | 流程触发条件显示名称 | 是 |  | 流程触发条件sql对应的中文显示名称 |

### mode_triggerworkflowsetdetail（数据审批详细信息）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| defaultvalue | clob | 失败信息 | 是 |  | 记录失败信息 |
| id | integer | ID | 否 |  |  |
| mainid | integer | 数据审批主id | 是 |  | 对应mode_triggerworkflowset表的id |
| modefieldid | integer | 模块字段名称 | 是 |  | 模块字段id，对应workflow_billfield表的id |
| wffieldid | integer | 流程字段名称 | 是 |  | 流程字段id，对应workflow_billfield表的id |

### modecode（字段编码基本信息）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| uuid | varchar2 | uuid | 是 |  |  |
| id | integer | ID | 是 |  |  |
| isuse | integer | 是否启用 | 是 |  | 1：启用 0：不启用 |
| modeid | integer | 模块id | 是 |  | 对应modeinfo表的id |
| codefieldid | integer | 编号字段 | 是 |  | 对应workflow_billfield表的id |
| currentcode | varchar2 | 当前流水(单独编码) | 是 |  |  |
| startcode | integer | 起始编号 | 是 |  |  |
| currentstr | varchar2 | 规则对应的str | 是 |  |  |
| currentnumber | varchar2 | 当前流水号 | 是 |  |  |
| serialbz | varchar2 | 当前单独流水标记位 | 是 |  |  |
| codemark | varchar2 | 编码标识 | 否 |  | 各个模块的编码标识，建模的是int类型，有些模块是非int。 |
| belongtyp | varchar2 | 标识字段 | 否 |  | 增加标识字段,用于编码服务 |
| fieldshowname | varchar2 | 字段标识 | 否 |  | 字段标识，用于编码服务 |

### modecode_daizi（编码代字设置功能基础表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| fieldvalue | varchar2 | 字段值 | 是 |  |  |
| shortvalue | varchar2 | 短值 | 是 |  |  |
| id | integer | id | 否 |  |  |
| codedetailid | varchar2 | 详细编码值 | 是 |  | modecodedetail 表对应的id |
| belongtype | varchar2 | 标识字段 | 否 |  | 增加标识字段，用于编码服务 |
| keymark | varchar2 | key值字段 | 否 |  | 增加key值字段，用于编码服务 |
| fieldname | varchar2 | 名称值字段 | 否 |  | 增加fieldname名称值字段，用于编码服务 |

### modecodedetail（字段编码详细信息）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| uuid | varchar2 | uuid | 是 |  |  |
| id | integer | ID | 是 |  |  |
| codemainid | integer | 字段编码主id | 是 |  | 对应modecode表的id |
| showname | integer | 显示名称 | 是 |  | 多语言标签id，对应htmllabelindex表的id |
| showtype | integer | 编码类型 | 是 |  | 1:年,月,日,模块名称 2:流水号 3:前缀 4:字段编码 5:日期字段 6:字符串 |
| showvalue | varchar2 | 编码的值 | 是 |  | 字段编码中设置的值 |
| codeorder | integer | 编码顺序 | 是 |  | 生成编码时，会根据编码顺序依次生成 |
| isserial | integer | 是否单独流水 | 是 |  | 1：是 0：否 单独流水，仅用在编码字段和日期字段 |
| tablename | varchar2 | 表名 | 是 |  | 编码字段和日期字段对应的数据库表名 |
| fieldname | varchar2 | 字段名 | 是 |  | 编码字段和日期字段对应的数据库字段名 |
| shownamestr | varchar2 | 显示名 | 是 |  |  |
| fieldnamestr | varchar2 | 字段内容 | 是 |  |  |

### modedatainputentry（字段联动设置基本信息）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| isenabled | integer | 是否启用 | 是 |  |  |
| id | integer | ID | 是 |  |  |
| modeid | integer | 模块id | 是 |  | 对应modeinfo表的id |
| triggername | varchar2 | 触发名称 | 是 |  |  |
| triggerfieldname | varchar2 | 触发字段 | 是 |  | 表现形式为field6239，即field加上对应字段的id |
| type | char | 触发字段类型 | 是 |  | 0：主表字段 1：子表字段 |
| detailindex | varchar2 | 明细索引 | 是 |  |  |
| isdel | integer | 联动明细数据时是否删除明细 | 否 |  | 0只添加明细 1	先删除已联动出的明细后再添加 |

### modedatainputfield（字段联动字段信息）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | ID | 是 |  |  |
| datainputid | integer | 字段联动主id | 是 |  | 对应modedatainputmain表的id |
| tableid | integer | 字段联动引用数据库表名id | 是 |  | 对应modedatainputtable表id |
| type | integer | 设置类型 | 是 |  | 1：:取值设置 2：赋值设置 |
| dbfieldname | varchar2 | 引用数据库表字段 | 是 |  |  |
| pagefieldname | varchar2 | 赋值字段 | 是 |  | field+字段id |
| treenodeid | varchar2 | 树节点id | 是 |  | 树字段联动使用 |
| pagefieldindex | integer | 判读主表还是明细表 | 是 |  | 0 主表  1 明细1 2明细2…… |
| conditions | integer | 关联关系 | 否 |  | 0 等于 1属于 |

### modedatainputmain（字段联动设置主信息）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | ID | 是 |  |  |
| entryid | integer | 基本信息id | 是 |  | 对应modedatainputentry表的id |
| whereclause | varchar2 | 表之间关联条件 | 是 |  |  |
| iscycle | integer | 4 | 是 |  | 暂定1（保留） |
| orderid | integer | 顺序 | 是 |  | 顺序（暂保留） |
| datasourcename | varchar2 | 数据源 | 是 |  |  |

### modefieldattr（布局字段属性表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | ID | 是 |  |  |
| modeid | integer | 模块id | 是 |  | 对应modeinfo表中的id |
| formid | integer | 表单id | 是 |  | 对应workflow_bill中的id |
| type | integer | 布局类型 | 是 |  | 0、显示； 1、新建； 2、编辑； 3、监控； 4、打印 |
| fieldid | integer | 字段id | 是 |  | 对应workflow_billfield表中的id |
| attrcontent | varchar2 | 字段属性内容 | 是 |  | 字段属性内容 |
| caltype | integer | 计算类型 | 是 |  | 1:dofieldsql 2:dofieldmath 3:dofielddate 4:dofieldsap |
| othertype | integer | 日期计算排除工作日 | 是 |  | 1：日期计算排除非工作日 0：日期计算不排除非工作日 |
| transtype | integer | 转换类型 | 是 |  | 1：金额转换显示 2：千分位转换显示 0：取消 |
| layoutid | integer | 布局id | 是 |  | 对应modehtmllayout表中的id |
| datasource | varchar2 | 数据源 | 是 |  |  |

### modeformfield（模块布局字段信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| modeid | integer | 模块id | 是 |  | 对应modeinfo表中的id |
| type | integer | 布局类型 | 是 |  | 0、显示； 1、新建； 2、编辑； 3、监控； 5、打印 |
| fieldid | integer | 字段id | 是 |  | 对应workflow_billfield表中的id |
| isview | integer | 是否显示 | 是 |  | 0：不显示 1：显示 |
| isedit | integer | 是否可编辑 | 是 |  | 0：不可编辑 1：可编辑 |
| ismandatory | integer | 是否必须输入 | 是 |  | 0：不是必须输入 1：必须输入 |
| orderid | number | 显示顺序 | 是 |  | 显示顺序 |
| layoutid | integer | 布局id | 是 |  | 对应modehtmllayout表中的id |
| ishide | integer | 是否隐藏 | 是 |  | 0：不隐藏 1：隐藏 |

### modeformfieldextend（表单字段扩展表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| formid | integer | 表单id | 是 |  |  |
| fieldid | integer | 字段id | 是 |  |  |
| needlog | integer | 是否记录日志 | 是 |  |  |
| isprompt | integer | 是否提交数据提醒 | 是 |  |  |
| needexcel | integer | 是否excel导出 | 否 | 1 |  |
| expendattr | varchar2 | 扩展属性 | 是 |  |  |
| impcheck | integer | 导入验证 | 是 |  |  |
| checkexpression | varchar2 | 验证表达式 | 是 |  |  |
| placeholder | varchar2 | 提示信息 | 是 |  |  |

### modeformgroup（布局明细组属性表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| modeid | integer | 模块id | 是 |  | 对应modeinfo表的id |
| formid | integer | 表单id | 是 |  | 对应workflow_billfield表的id |
| type | integer | 布局类型 | 是 |  | 0、显示  1、新建  2、编辑  3、监控  4、打印 |
| groupid | integer | 组id | 是 |  |  |
| isadd | integer | 是否允许新增明细 | 是 |  | 1：是 0：否 |
| isedit | integer | 是否允许修改已有明细 | 是 |  | 1：是 0：否 |
| isdelete | integer | 是否允许删除已有明细 | 是 |  | 1：是 0：否 |
| ishidenull | integer | 是否打印空明细 | 是 |  | (暂保留) |
| isneed | integer | 必须新增明细 | 是 |  | 1：是 0：否 |
| isdefault | integer | 是否新增默认空明细 | 是 |  | 1：是 0：否 |
| layoutid | integer | 布局id | 是 |  | 对应modehtmllayout表的id |
| iscopy | integer | 是否允许复制明细 | 是 |  | 1：是 0：否 |
| isprintserial | char | 是否允许打印 | 是 |  |  |
| allowscroll | char | 滚动条 | 是 |  |  |
| isopensapmul | integer | 是否支持sap | 是 |  |  |

### modehtmllayout（模块布局基本信息）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| id | integer | ID | 是 |  |  |
| modeid | integer | 模块id | 是 |  | 对应modeinfo表中的id |
| formid | integer | 表单id | 是 |  | 对应workflow_bill表中的id |
| type | integer | 布局类型 | 是 |  | 0、显示1、新建2、编辑3、监控4、打印 |
| layoutname | varchar2 | 布局名称 | 是 |  |  |
| syspath | varchar2 | 布局路径 | 是 |  | 对应存储在服务器上的绝对路径 |
| colsperrow | integer | 每行显示字段数 | 是 |  | 用于生成布局 |
| cssfile | integer | css样式id | 是 |  | 对应workflow_crmcssfile表中的id，用于布局中的不同样式 |
| isdefault | integer | 是否默认布局 | 是 |  | 0：非默认布局 1：默认布局 同一种类型的布局只能有一个默认布局 |
| version | integer | 版本 | 是 | 0 |  |
| operuser | integer | 使用者 | 是 |  |  |
| opertime | varchar2 | 使用时间 | 是 |  |  |
| datajson | clob | 日期json数据 | 是 |  |  |
| pluginjson | clob | 插件json数据 | 是 |  |  |
| scripts | clob | 脚本 | 是 |  |  |
| scriptstr | clob | 脚本样 | 是 |  |  |
| stylestr | clob | 样式 | 是 |  |  |

### modeinfo（模块基本信息表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| empowmenttype | varchar2 | 自定义目录 | 是 |  | 值由逗号分隔，逗号前0表示临时赋权，1表示插入赋权，逗号后0表示未做自定义配置，1表示做了自定义配置 |
| id | integer | 模块id | 是 |  |  |
| modename | varchar2 | 名称 | 是 |  |  |
| modedesc | varchar2 | 描述 | 是 |  |  |
| modetype | integer | 所属应用 | 是 |  | 对应表modetreefield中的id |
| formid | integer | 表单 | 是 |  | 对应表workflow_bill中的id,表单建模中使用的表单一般都是自定义表单，formid的值一般都是小于0的整数 |
| maincategory | integer | 附件上传1级目录 | 是 |  | 附件上传目录，字段maincategory、subcategory和seccategory结合使用，共同组成附件上传目录 |
| subcategory | integer | 附件上传2级目录 | 是 |  | 同上 |
| seccategory | integer | 附件上传3级目录 | 是 |  | 同上 |
| isimportdetail | integer | 允许创建时导入明细 | 是 |  | 勾选此选项可以在新建时，使用excel导入明细 |
| codeid | integer | 勾选此选项可以在新建时，使用excel导入明细         10 | 是 |  | 编码id(暂保留) |
| custompage | varchar2 | 编码id(暂保留)         11 | 是 |  | 自定义页面地址，二次开发使用 |
| defaultshared | char | 是否允许修改默认共享 | 是 |  | 0：不允许 1：允许 允许时，有完全控制权限的用户可以新增或删除默认共享 |
| nondefaultshared | char | 是否允许修改非默认共享 | 是 |  | 0：不允许 1：允许 允许时，有完全控制权限的用户可以新增或删除非默认共享 |
| dsporder | float | 显示顺序 | 是 |  |  |
| modecode | varchar2 | 15 | 是 |  | 32位uuid，导入模块时的唯一识别判断 |
| isdelete | integer | 是否逻辑删除 | 是 |  | 0：未删除  1：已删除 已删除的模块不会显示出来 |
| subcompanyid | integer | 所属分部 | 是 |  | 对应表hrmsubcompany中的id字段，用于表单建模分权功能 |
| isallowreply | integer | 是否允许回复 | 是 |  | 0：不允许回复 1：允许回复 |
| categorytype | integer | 附件上传目录类型 | 是 |  | 0：固定目录 1：选择目录 |
| selectcategory | integer | 选择框字段id | 是 |  |  |
| fileformat | varchar2 | 附件字段 | 是 |  |  |
| isaddrightbyworkflow | integer | 是否流程赋权 | 是 |  |  |
| istagset | integer | 是否开启标签 | 是 |  |  |
| replyposition | integer | 回复评论显示位置 | 是 |  |  |
| iswatermark | integer | 是否水印 | 是 |  |  |
| isimportdetailofeditlayout | integer | 是否明细导入 | 是 |  |  |

### moderightinfo（模块权限设置表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| browsersharetype | integer | 浏览框数据权限类型 | 是 |  |  |
| javafileaddress | varchar2 | java条件 | 是 |  |  |
| id | integer | ID | 是 |  |  |
| modeid | integer | 模块id | 是 |  | 对应modeinfo表中的id |
| righttype | integer | 权限级别 | 是 |  | 0、新建；1、查看；2、编辑；3、完全控制；4、监控；5、批量导入99、没有权限 |
| sharetype | integer | 权限类型 | 是 |  | 1、人员；2、分部；3、部门；4、角色；5、所有人；6、岗位；7、矩阵 ; 1000、模块字段 ;80、创建人本人；81、创建人直接上级 84、创建人分部 85、创建人部门89、创建人所有上级90、创建人本岗位 |
| relatedid | integer | 共享对象id | 是 |  | 如：共享对象为人员时，为人员的id，共享对象为部门时，为部门id，共享对象为岗位是，为岗位id |
| rolelevel | integer | 共享级别(角色) | 是 |  | 0、部门；1、分部；2、总部； |
| showlevel | integer | 安全级别下限 | 是 |  | 安全级别范围最小值 |
| javafilename | varchar2 | java接口 | 是 |  | 仅用于拿实际表单创建的虚拟表单，模块的默认共享 |
| layoutid | integer | 查看布局id | 是 |  | 对应modehtmllayout表中的id |
| layoutid1 | integer | 编辑布局id | 是 |  | 对应modehtmllayout表中的id |
| layoutorder | integer | 布局级别 | 是 |  | 布局级别值越小，优先级越高 |
| isrolelimited | integer | 是否受角色范围限制 | 是 |  | 0：否，1：是，受范围限制时，角色中的部分人员有权限，不受限制时按照角色级别，角色中的所有人用于权限 |
| rolefieldtype | integer | 字段类型(角色) | 是 |  | 1：人员  2：部门 3：分部 |
| rolefield | integer | 字段id(角色) | 是 |  | 对应workflow_billfield表中的id 其中-101表示创建人；-102表示创建人部门；-103表示创建人分部 |
| higherlevel | integer | 上级关系 | 是 |  | 仅用在共享在模块主字段为人员时。 1：创建人本人  2：创建人直接上级  3：创建人所有上级 |
| importtype | integer | 导入类型 | 是 |  | 1：追加 2：覆盖 3：更新 |
| conditiontype | integer | 权限条件类型 | 是 |  | 1：普通类型 2：sql类型  |
| conditionsql | varchar2 | 权限条件sql | 是 |  | 权限条件sql |
| conditiontext | varchar2 | 权限条件显示名 | 是 |  | 权限条件sql显示名称 |
| showlevel2 | integer | 安全级别上限 | 是 |  | 安全级别范围最大值 |
| modifytime | varchar2 | 安全级别范围最大值         21 | 是 |  | 单条权限重构时间，次数据没有值时，单条权限重构不能显示，只有值时才会显示 |
| hrmcompanyvirtualtype | varchar2 | 多维度组织结构id | 是 |  | 保存多维度组织结构的id |
| orgrelation | integer | 关联 | 是 |  | 1 所有上级  2所有下级 |
| joblevel | integer | 岗位级别 | 是 |  | 0、部门； 1、分部； 2、总部； |
| jobleveltext | varchar2 | 岗位级别指定对象id | 是 |  | 保存岗位级别对应的对象以逗号分隔的id串 |

### moderightinfo_matrix（建模中权限支持矩阵表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| rightid | integer | 权限id | 是 |  |  |
| matrix | integer | 矩阵 | 是 |  |  |
| value_field | integer | 字段值 | 是 |  |  |

### moderightinfo_matrixcondition（建模权限支持矩阵条件表）

| 字段名 | 类型 | 说明 | 可空 | 默认值 | 备注 |
|--------|------|------|------|--------|------|
| rightid | integer | 权限id | 是 |  |  |
| condition_field | integer | 字段条件 | 是 |  |  |
| fieldid | integer | 字段id | 是 |  |  |

