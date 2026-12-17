package edu.caams.infrastructure.persistence.sqlite;
import edu.caams.domain.student.*;
import edu.caams.domain.shared.BusinessException;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;
class StudentRepositoryTest {
    @TempDir Path temp;
    @Test void crudDuplicateAndRestart() throws Exception {
        var db=new Database(temp.resolve("test.db"));db.initialize();var r=new SqliteStudentRepository(db);
        var x=r.insert(new Student(0,"TEST001","测试","软件工程","1班"));
        assertEquals(x,r.findById(x.id()).orElseThrow());assertEquals(1,r.search("TEST001").size());
        assertThrows(BusinessException.class,()->r.insert(new Student(0,"TEST001","重复","软件工程","1班")));
        r.update(x.withDetails("更新","软件工程","2班"));db.initialize();assertEquals("更新",r.findById(x.id()).orElseThrow().name());
        r.delete(x.id());assertTrue(r.findById(x.id()).isEmpty());
    }
    @Test void noReseedAfterDeleting() throws Exception {
        var db=new Database(temp.resolve("test.db"));db.initialize();var r=new SqliteStudentRepository(db);var x=r.search("DEMO001").getFirst();r.delete(x.id());db.initialize();assertTrue(r.search("DEMO001").isEmpty());
    }
}
