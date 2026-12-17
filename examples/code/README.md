# EX10/EX11 与 DEV01–06 代码样板
- DEV01 Maven/JavaFX骨架：pom、MainApplication、ApplicationContext、FXML/CSS。
- DEV02/03：StudentService/StudentRepository/SqliteStudentRepository、学生页面，使用真实SQLite表；仅学生样板表，尚无跨模块FK和账户联动；正式CRUD补齐事务、引用保护及账户创建。UI模拟教务员，不是安全认证。
- DEV04/EX09–10：TimeSlot、EnrollmentRule五个策略、EnrollmentService、EnrollmentStore，内存拷贝写事务；正式模块需JDBC适配器、真实授权与名单查询。样板以studentId+offeringId为逻辑键，最终DB另有id。
- DEV05：BusinessException、SessionContext、页面异常提示；生产认证待A。
- DEV06/EX11：JUnit EnrollmentServiceTest/StudentRepositoryTest；另有无依赖 CoreSmoke（JDK21直接执行），用于当前环境核验核心规则。JUnit和JavaFX测试尚需Maven依赖。
- 所有已给代码是起点，不替代各成员正式M1–M3的分析设计。不得以样板测试覆盖宣称75项计划全部通过。
