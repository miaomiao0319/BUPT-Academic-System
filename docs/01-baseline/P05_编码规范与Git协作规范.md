# 编码与 Git 协作规范
## Java
类 PascalCase；方法/字段 lowerCamelCase；常量 UPPER_SNAKE_CASE；包全小写；4空格缩进、UTF-8、每类一个主要职责。使用显式类型和 record/enum 适当表达值；领域类保持纯 Java，不依赖 JavaFX/JDBC；SQL 参数绑定，try-with-resources；异常不可吞、禁止打印凭据。UI 禁止直接写 SQL/业务规则，业务失败使用统一错误代码；日志只记录必要 ID/事件，不记录成绩/密码。数据库事务边界明确；任何关键变更必须提供测试。不得以 AI 生成结果替代人工审核，不编造截图/测试记录。
## Git
`main` 为集成分支；每项任务建 Issue（模块、F/UC/BR、交付、验收、依赖、负责人）；从 main 建 `feat/<module>-<topic>`、`docs/...`、`test/...`、`fix/...`。提交使用 feat/fix/docs/test/refactor/chore 前缀；PR 关联 Issue `Closes #n`，说明变更、截图/测试、影响模型与契约；非作者至少一人批准且 CI 通过；公共接口/数据库/规则由 A 与相关所有者批准。禁向 main 直接推送（由 A 配置保护；如仓库套餐不支持强制审核，人工执行）。
## 模型及文档
Astah 二进制不可文本合并，主模型由 A 受控集成；图号、UC/OC/F/BR 编号不重排；图片文件与 MD 路径同步；文档以 Markdown 为协作源，Word 由 A 最终整合；私有数据、运行数据库、target、IDE 缓存不入库。
## 交叉审核
A：公共接口与架构；B：A/E 基础实体和考试成绩；C：D/E 时间及冲突；D：B/C 选课/容量；E：B/C/D 异常和集成。B 负责20项功能但 CRUD 复用，成绩另分 Issue，不调整已确认分工。每人负责自己模块测试，不把测试外包 E。
## AI 协作
允许用于规范、草稿、实现建议、测试样例；成员需阅读并修改输出、核对课程符号和业务逻辑、实际运行；PR 写明使用方式及人工验证证据。不得粘贴隐私或将 AI 输出直接视作真实运行结果。


## Draw.io 绘图交付要求（V1.0.2）
使用 draw.io 绘制辅助图或草稿时，须导出含图表副本的可编辑 PNG（File → Export As → PNG → Include a copy of my diagram），推荐 200%–300% 缩放，白底、无网格/阴影，检查线条、箭头、文字与布局无重叠、裁切；重新打开 PNG 验证可编辑性。原始 PNG 入库，`.drawio` 可作为备份。详见 P03。正式 UML 仍需真实 Astah 模型及抓图，不得以 draw.io 图替代。
