# EX01–EX12 贯穿式学生选课参考样板
本目录含7张独立 SVG/PNG及对应PlantUML文本（可编辑参考，未调用PlantUML渲染器；PNG来自SVG）。它们不是 Astah 抓图，也不是完整27图。按照课程要求，A/D在统一Astah版本复画并验证后，从实际模型导出替换。

|示例|文件|复画要点|
|---|---|---|
|EX01|EX01_UseCase|创建Actor Student（显示学生），系统边界、三个目标用例、关联；选课规则写扩展而非强行include|
|EX02|../documentation/EX02_完整用例_UC11.md|完整用例文本|
|EX03|EX03_DomainModel|概念类三种，关联名称及两端多重性；不显示操作|
|EX04|EX04_SSD|创建Actor和黑盒:System；系统事件与结果；getAvailableOfferings为完整系统契约，M0切片只实现enroll/withdraw|
|EX05|../documentation/EX05_操作契约_OC05.md|成功状态变化，失败无写入|
|EX06|EX06_DesignSequence|局部设计交互，展示事务回调中的规则和持久化调用；身份/对象创建用注释简化，失败通过异常回滚；正式图应补充JavaFX UI对象、身份守卫和异常展示|
|EX07|EX07_DesignClass|显示关键字段及方法，省略getter和部分类型参数；从实际Java类核对、补全；接口Tx是嵌套类型|
|EX08|EX08_StateMachine|有效选课记录状态，不含失败状态|
|EX09|EX09_Strategy|应用服务持有规则列表，五个实现；不宣称Composite已实现|
|EX10|../code/README.md|EnrollmentService及规则Java源码|
|EX11|../code/README.md|JUnit测试+纯Java smoke|
|EX12|../documentation/EX12_报告样例页说明.md|P08报告模板示例页|

复画检查：先建公共类/接口；同名元素从模型树拖入，不能每图复制一套类；分别创建用例图、类图、顺序图、状态机图；设置属性/操作和可见性、关联端多重性、消息对应操作、守卫条件；统一 P03 样式；在 100% 比例查看每个标签；导出PNG并保存实际截图。复画的 `.asta` 由 A 集成。图中缩略语义应以代码和完整用例/契约为准。


## Draw.io 绘图及 PNG 保存要求（V1.0.2，全员必读）
如使用 draw.io（diagrams.net）绘制架构图、辅助示意图或 UML 草稿，必须保存为**含源模型的可编辑 PNG**，而非仅保存 `.drawio` 或截屏。操作：File → Export As → PNG，勾选 Include a copy of my diagram（包含图表副本）；Zoom 建议 200%–300%，复杂图按实际阅读效果提高分辨率（通常宽度至少 1800 px），白色背景、关闭网格和阴影、保留适量边距（建议 10–20 px），不要裁掉连接线或标注。也可使用 Save As → Editable Bitmap Image (.png)，但须检查导出的分辨率。保留 `.drawio` 源文件作为可选备份；PNG 命名 `<图号>_<图名>.png`，原文件直接提交，不经过聊天软件压缩或二次截图。导出后重新在 draw.io 打开 PNG，确认可编辑；以 100% 查看并检查 Word 实际插入尺寸，确保箭头、多重性、文字和线条清晰，无重叠、遮挡、裁切或不必要的交叉。PNG 格式本身不保证布局正确，必须进行人工排版审查。PR 审核不通过则返修。

注意：draw.io 仅用于辅助绘图/草稿；课程明确要求 Astah（或 Rational Rose）模型抓图，正式 UML 图仍须由真实 Astah 模型导出并保留 `.asta`，不能用 draw.io PNG 冒充 Astah 抓图。既有 27 张图清单、成员分工及唯一 Word 报告规则不变。

官方操作说明：https://www.drawio.com/docs/manual/export/export-to-png/
