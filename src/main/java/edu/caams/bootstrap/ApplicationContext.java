package edu.caams.bootstrap;
import edu.caams.application.auth.SessionContext;
import edu.caams.application.masterdata.StudentService;
import edu.caams.domain.account.Role;
import edu.caams.infrastructure.persistence.sqlite.*;
import java.nio.file.Path;
/** M0 示例启动，不是生产认证。A 在 M4 替换模拟会话。 */
public final class ApplicationContext {
    private final StudentService students;
    public ApplicationContext(Path path) throws Exception {
        var db=new Database(path);db.initialize();
        students=new StudentService(new SqliteStudentRepository(db),new SessionContext(1,Role.ACADEMIC_STAFF));
    }
    public StudentService students(){return students;}
}
