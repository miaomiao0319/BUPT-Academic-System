# UML 建模规范与示例

## 1. 工具与主模型
统一 Astah（版本待所有人实际确认），先在同版软件建立 `models/templates/CAAMS-Template.asta`。A 创建包 Requirements / Analysis / Design / Behavior / Patterns / Architecture，B 创建公共概念类；每个成员从模板创建自己的副本，禁止同一文件同时编辑。A 先用两个含同名公共类的试验模型验证迁移/合并后引用是否复用；不可靠则串行主模型维护。PlantUML/SVG 参考只作复画依据，不能当作 Astah 抓图。正式提交 `models/master/CAAMS-Master.asta` 和 `assets/uml/<编号>_<名称>.png`。

## 2. 统一风格
白底、浅蓝 #EDF3FA 或白色元素，深灰/黑边与连线，蓝 #064397 仅少量强调；禁渐变、阴影、花式图标。中文微软雅黑（若不可用统一等效字体），英文 Arial；同图字号统一，类名粗体；横平竖直尽量减少交叉。用例中文动宾，概念/设计类英文 PascalCase，属性/方法 lowerCamelCase，枚举 UPPER_SNAKE_CASE。多重性 `1, 0..1, 0..*, 1..*`，关联端标签不得压线。线条从形状边缘连接，不穿越其它元素。Word 中可读最小字号约9pt，复杂图单独横向页面，不缩成一团。导出PNG（优先2倍或宽度≥1800px）或矢量；实际 Astah 画面截图另存可证明来源的原图。

## 3. 语义检查
- UC：参与者在系统边界外；用例是用户目标；include 指向必含用例，extend 指向被扩展用例；不画业务先后顺序。
- 完整用例：范围/级别/参与者/涉众/前置/成功保证/主成功场景/扩展/特殊需求；主流程编号，扩展如 4a，避免界面按钮和实现细节。
- DM：现实概念及概念属性、关联、多重性；无软件方法、Controller、Repository、外键。
- SSD：参与者和 :System 黑盒；系统事件动词+必要参数，返回可省略；不展开内部对象。
- 操作契约：系统事件、交叉引用、前置、成功后置；描述实例创建/关联建立/状态变化，不写算法。失败不改变领域状态。
- SD：对象写 `objectName:ClassName`；同步消息实线实心箭头、返回虚线开放箭头；执行规格表示行为执行；`alt [条件]` 分支互斥；创建消息指向新对象头；消息与 DCD 方法匹配。系统级操作映射到应用服务，UI 不越层。
- DCD：属性可见性、类型、方法参数返回值；实线三角泛化、虚线三角实现；依赖虚线开放箭头；组合仅真实生命周期所有权时用。
- STM：选择一个对象的生命周期，初始伪状态实心圆，状态圆角矩形，转换 `event [guard] / action`；不要把校验失败当成不存在对象的状态。
- GRASP：通过职责说明和交互图体现 Creator/Expert/Controller/High Cohesion/Low Coupling。规则对象实现共同接口，可独立替换；若不需要递归统一组合，不使用 Composite。

## 4. 贯穿示例
参阅 `examples/uml/README.md`、EX01–EX12。示例代码是可执行参考切片，不是全系统；A、D 将参考图在 Astah 复画并复核；B/C/E 参加接口和规则审查。课程来源：No.4 13–16页、No.8 45–47页、No.9 8–10页；其他规范为项目统一约定。

## 5. 图说明模板
图号、名称、对应需求/用例/规则；建模目的；元素/关系；正常/异常行为；关键设计决策；与上下游图及代码的对应；审查人。用 `examples/documentation/模型说明模板.md`。


## Draw.io 绘图及 PNG 保存要求（V1.0.2，全员必读）
如使用 draw.io（diagrams.net）绘制架构图、辅助示意图或 UML 草稿，必须保存为**含源模型的可编辑 PNG**，而非仅保存 `.drawio` 或截屏。操作：File → Export As → PNG，勾选 Include a copy of my diagram（包含图表副本）；Zoom 建议 200%–300%，复杂图按实际阅读效果提高分辨率（通常宽度至少 1800 px），白色背景、关闭网格和阴影、保留适量边距（建议 10–20 px），不要裁掉连接线或标注。也可使用 Save As → Editable Bitmap Image (.png)，但须检查导出的分辨率。保留 `.drawio` 源文件作为可选备份；PNG 命名 `<图号>_<图名>.png`，原文件直接提交，不经过聊天软件压缩或二次截图。导出后重新在 draw.io 打开 PNG，确认可编辑；以 100% 查看并检查 Word 实际插入尺寸，确保箭头、多重性、文字和线条清晰，无重叠、遮挡、裁切或不必要的交叉。PNG 格式本身不保证布局正确，必须进行人工排版审查。PR 审核不通过则返修。

注意：draw.io 仅用于辅助绘图/草稿；课程明确要求 Astah（或 Rational Rose）模型抓图，正式 UML 图仍须由真实 Astah 模型导出并保留 `.asta`，不能用 draw.io PNG 冒充 Astah 抓图。既有 27 张图清单、成员分工及唯一 Word 报告规则不变。

官方操作说明：https://www.drawio.com/docs/manual/export/export-to-png/
