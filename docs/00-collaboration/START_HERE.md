# 五人开发启动指南（V1.0.2 补充，不修改原基准）

## 1. A 的仓库准备
- 本整合包已经包含公共基准与协作文件。以含 pom.xml、README.md、AGENTS.md 的 BUPT-Academic-System 为仓库根目录，保留 `.github` 等隐藏目录。
- 建议私有仓库；邀请 B–E，成员接受邀请。创建 M0–M6 milestones、Projects 状态 Backlog / Ready / In progress / Review / Done；标签 `contract-change`、`blocked`、`module:*` 按需要建立。
- 若套餐支持，保护 main：PR 必须、至少一名非作者批准、CI `verify` 通过、解决讨论、禁止 force push 和删除。先运行 CI 以发现实际检查名称。若不支持保护，仍人工执行同样规则，由 A 合并；不为保护而公开课程资料。
- 从 `ISSUE_SEEDS.md` 建立第一批 M0 Issue，指定真实 GitHub 账号。M0 通过之前只开放环境、公共样板、契约审核和复画任务。A 在门禁 Issue 逐条登记证据后才开放 M1。

## 2. 全员第一次工作
1. `git clone <仓库HTTPS或SSH地址>`，进入克隆目录；`git status`，`git branch --show-current`。
2. 阅读根目录 README、AGENTS、CONTRIBUTING、P01–P07、个人任务书、M0 门禁和相关 EX 示例。
3. 验证 Git/JDK21/Maven/Astah，按 README 验证公共工程。提交环境版本和真实结果至自己的 M0 Issue（不提交私人信息）。
4. 在 Projects 找到 A 已指定给你的 Ready Issue，将其标记 In progress。若依赖未通过，标记 blocked，不擅自改他人代码。
5. 在 Codex/IDE 中打开仓库根目录。使用 `prompts/01_START_TASK.md` 开始，再由本人审核计划，使用 02 执行。用普通对话 AI 时需主动附对应文件或粘贴内容；仅提供仓库链接不保证它能读私有仓库。

## 3. 每项任务的 Git 操作（PowerShell 示例）
```powershell
git switch main
git pull --ff-only origin main
git switch -c docs/enrollment-uc11-42
# 修改及本地验证之后
git status
git diff
git add -- docs/02-requirements/enrollment.md
git diff --cached
git commit -m "docs(enrollment): describe UC11 (#42)"
git push -u origin docs/enrollment-uc11-42
```
以上 42 和路径是示例，以真实 Issue 和实际文件为准。代码任务可用 `feat/<module>-<topic>-<issue>`，测试 `test/...`，修复 `fix/...`，公共配置 `chore/...`。只暂存本任务文件，不盲目 git add .。工作区已有修改时先保护自己的工作，不强行切换。

## 4. PR 和审查
- GitHub New pull request：base main，compare 当前功能分支，填写原 PR 模板；完成任务才使用 `Closes #42`，部分提交使用 `Refs #42` 或 `Related to #42`；附验证证据和未验证项。草稿 PR 不代表完成。
- 作者不能批准自己的 PR。普通 PR 由至少一位非作者审核，A 作为合并人；公共变更 A 和受影响所有者共同确认。CI 绿不等于 UML、业务正确，另需人工核对。可使用 `prompts/04_REVIEW_PR.md` 辅助审核。
- 请求修改后在原分支继续提交并 push，PR 自动更新，重新审核。合并前用 `git fetch origin`、在功能分支 `git merge origin/main` 同步（若冲突先与所有者沟通，禁止强推/覆盖别人成果）；解决后重跑验证。
- A 确认后建议 Squash and merge；任务完成后关闭 Issue（Closes 自动关闭时无需重复）并标 Done。未完成的拆分 Issue 不标 Done。合并后 `git switch main; git pull --ff-only origin main`，确认已合并再删除本地功能分支；删除远端分支由 A 或平台完成。

## 5. 文件怎么交
|交付物|目录|
|---|---|
|需求/用例、分析、设计、实现说明|docs/02-requirements 至 05-implementation，按模块独立 Markdown|
|可编辑模型|models/modules/<成员>-<模块>.asta，主模型只由 A 更新|
|正式图|assets/uml/<图号>_<名称>.png，真实 Astah 导出；辅助 draw.io 图含源数据 PNG|
|代码|src/main/java/edu/caams 对应模块；资源 src/main/resources|
|测试|src/test；docs/06-testing；assets/tests|
|运行截图|assets/ui，文件名带模块/场景，真实截图|
|最终报告|docs/07-report，由 A 维护唯一 Word|

共享表、领域模型和联合图由既定主责维护，其他人提出 Issue/评论或提交分离的草稿，不同时写同一二进制文件。M1–M3 设计成果先审核；可以在本模块设计通过后开始 M4，不必等所有模块。完整 Maven/JavaFX/Astah 仍需本地验证，不伪造证据。
