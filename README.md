# ecology-oa-dev-skill

泛微 Ecology OA 二次开发 WorkBuddy Skill — 标准化代码模板和开发模式，适用于所有泛微 Ecology E9 二次开发项目。

## 功能概览

- **后端 Action/Job 代码模板**：校验、邮件、建模导入、外部对接等完整模板
- **前端 JS 扩展**：WfForm（流程表单）、ModeForm（建模卡片）、ModeList（建模列表）API 速查与按钮模板
- **ESB 统一入口**：Action 和 Job 通过 ESB 功能在线配置管理，无需重启 OA 服务
- **建模表写入三件套**：getModeDataNewId → UPDATE → editModeDataShare
- **E9 系统表结构参考**：workflow、modeinfo 等核心表字段定义
- **项目自定义工具类**：EmailHandler（邮件发送）、FileHandler（附件读取/解压）

## 文件结构

```
SKILL.md                          # Skill 主入口（精简索引版，72行）
meta.json                         # Skill 元数据
references/
├── backend-api-quickref.md       # 后端 API 速查（工具类、建模写入、HTTP/JSON/SQL）
├── frontend-api-quickref.md      # 前端 API 对比速查（WfForm/ModeForm/ModeList）
├── action-templates.md           # Action/Job 完整代码模板
├── dev-scenarios.md              # 校验/同步/对接等完整场景示例
├── frontend-wfform.md            # WfForm 完整 API + 场景示例
├── frontend-modeform.md          # ModeForm 完整 API + WfForm 差异对照
├── frontend-modelist.md          # ModeList 完整 API
├── frontend-button-templates.md  # 前端按钮 JS 模板（列表/卡片/确认框/字段读取）
├── E9-table-structures.md        # E9 系统表结构参考
└── common-utils/
    ├── EmailHandler.java          # 邮件发送工具类源码
    └── FileHandler.java           # 附件读取/解压工具类源码
```

## 使用方式

本 Skill 为 [WorkBuddy](https://www.codebuddy.cn/) AI 助手的自定义 Skill，安装后可在对话中直接触发泛微 OA 开发相关能力。

### 安装

1. 将整个目录复制到 `~/.workbuddy/skills/ecology-oa-dev/`
2. 重启 WorkBuddy 或刷新 Skill 列表即可生效

### 触发词

泛微OA开发、Ecology二次开发、OA Action、ESB接口、建模表写入、WfForm、ModeForm、ModeList

## ESB 封装机制

ESB 应用模块会在后端 Action 返回结果上再套一层：
- 后端 Action 返回 `code="1"` → ESB 封装后前端接收 `code="100"`
- 后端 Action 返回 `code="0"` → 前端接收的 code 不等于 `"100"`
- 前端 JS 判断 `code == '100'` 即为成功

## 版本历史

- **v2.1.0** — 结构重构：SKILL.md 精简至72行索引版，新增 backend-api-quickref.md 和 frontend-api-quickref.md
- **v2.0.0** — 新增前端按钮 JS 模板、ESB 封装机制说明、组件类型速查更新
- **v1.0.0** — 初始版本：Action/Job 模板、WfForm/ModeForm/ModeList API、E9 表结构

## License

MIT