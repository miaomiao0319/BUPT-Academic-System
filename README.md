# BUPT-Academic-System | 学院教务管理系统 CAAMS
**V1.0.2 + 协作补充包 / UI D 已确认；本包是可发给团队的基准、样板及工程起点，不是已完成的38功能系统。**

## 团队协作入口
- [成员启动指南](docs/00-collaboration/START_HERE.md)
- [AI 工作规范](AGENTS.md)
- [首批 M0 Issue 模板](docs/00-collaboration/ISSUE_SEEDS.md)
- [通用 Prompt 使用说明](prompts/README.md)

## 先读什么
1. `docs/01-baseline/P01_项目基准方案.md`：38功能、27图、20用例、12契约、里程碑。
2. `tasks/A_成员任务书.md` 至 `E_成员任务书.md`：各人职责与交付。组长转发给全体。
3. P02/P03/P04：规则、UML、跨模块契约；先确认，后独立开发。
4. P06及 `examples/ui/CAAMS_UI_D.html`：选定风格D；P08为Word模板。
5. `examples/uml/README.md`：七张视觉参考图和可编辑 PlantUML 文本、Astah复画步骤；EX02/05/12在 documentation，EX10/11在代码与测试。
6. `docs/01-baseline/M0_门禁与启动清单.md` 和 `docs/01-baseline/M0_验证记录.md`：未完成的实机验证。

## 安装及验证（Windows）
- 安装 JDK 21、Git、IntelliJ IDEA（或任意IDE）、Maven 3.9.x；全员统一 Astah 版本/许可。配置 JAVA_HOME 与 PATH；打开 PowerShell：`java -version`、`javac -version`、`mvn -version`。Maven依赖采用已知固定版本起点，并非宣称最新，A需在真实环境核验。
- 解压后在含 pom.xml 的目录执行 `mvn -B clean verify`；第一次联网下载依赖。查看 target/surefire-reports 和 target/site/jacoco/index.html。
- 由 A 生成真正的 Maven Wrapper（本包不伪造脚本）：`mvn -N org.apache.maven.plugins:maven-wrapper-plugin:3.3.2:wrapper -Dmaven=3.9.9`；将生成的 `mvnw`, `mvnw.cmd`, `.mvn/wrapper/` 提交；之后 `./mvnw.cmd clean verify`（PowerShell 可写 `.\mvnw.cmd clean verify`）。CI 在 Wrapper 尚未生成时回退到 Maven。
- 启动：`mvn javafx:run`；生成 Wrapper 后 `.\mvnw.cmd javafx:run`。首次创建 `%USERPROFILE%/.caams-m0/caams-demo.db`（演示专用），两条虚构记录；学生 CRUD 可验证；其他导航标注待实现。没有正式登录，模拟身份不能用于正式交付。删除演示DB可重置；关闭应用后再操作文件。
- 无Maven依赖时可执行 `powershell -ExecutionPolicy Bypass -File examples/code/run-core-smoke.ps1`（或 Linux `bash examples/code/run-core-smoke.sh`）验证纯Java切片。此检查不是JUnit或JavaFX运行证明。
- JavaFX公共样板通过后，复制页面结构及CSS，替换本模块service。正式数据库迁移增加在 `src/main/resources/db/`，不能覆盖历史数据。

## 建库与模型
真实运行 SQL 只在 src/main/resources/db/schema.sql（M0学生表+seed）；其他表为P04逻辑设计，待M3/M4定稿。Astah可编辑主模型必须在实际Astah中建立；本包的SVG/PNG及PlantUML不等于 .asta。

## GitHub 启动
A创建空仓库，解压文件后 `git init -b main`、`git add .`、`git commit -m "chore: bootstrap CAAMS M0 baseline"`，设置真实远程后 push。建立 M0–M6 milestone、Projects列（Backlog/Ready/In progress/Review/Done）、Issue、保护main；先发M0任务，再开业务Issue。仓库和CI未实际创建/运行。

## 交付组织
`docs/01-baseline` 公共；`docs/02-requirements` 至 `07-report` 后续成果；`tasks` 个人任务；`examples` 参考；`models` Astah源；`assets` 正式证据；`src` 工程；`.github` CI/Issue/PR。最终仅按老师要求提交Word，其余内留/演示。

## 最终实验报告唯一维护规则（V1.0.1）
全组只编写、维护并最终提交一份 Word 实验报告，由 A 基于 P08 模板统一汇总与排版。B—E 不编写个人实验报告，也不另交个人 Word 或独立报告章节稿；各成员仅按任务提交共享 Markdown 需求/分析/设计/实现材料、Astah 源模型及导出图片、代码、测试与运行证据。A 从共享材料整理报告正文，全体审核事实和模型一致性。原有五人业务分工、38项功能、30条业务规则、27张模型图、20份用例、12份契约、75项计划测试及 UI D 均不变。


## Draw.io 绘图交付要求（V1.0.2）
使用 draw.io 绘制辅助图或草稿时，须导出含图表副本的可编辑 PNG（File → Export As → PNG → Include a copy of my diagram），推荐 200%–300% 缩放，白底、无网格/阴影，检查线条、箭头、文字与布局无重叠、裁切；重新打开 PNG 验证可编辑性。原始 PNG 入库，`.drawio` 可作为备份。详见 P03。正式 UML 仍需真实 Astah 模型及抓图，不得以 draw.io 图替代。
