package edu.caams.infrastructure.persistence.sqlite;
import edu.caams.domain.student.*;
import edu.caams.domain.shared.BusinessException;
import java.sql.*;
import java.util.*;
public final class SqliteStudentRepository implements StudentRepository {
    private final Database database;
    public SqliteStudentRepository(Database database) { this.database=database; }
    private BusinessException failure(SQLException e) {
        if(e.getErrorCode()==19) return new BusinessException("CONSTRAINT","编号重复、数据非法或记录已被引用");
        org.slf4j.LoggerFactory.getLogger(getClass()).error("Student persistence failure: code={}",e.getErrorCode());
        return new BusinessException("DATABASE_ERROR","数据操作失败，请联系教务员");
    }
    private Student read(ResultSet r) throws SQLException { return new Student(r.getLong("id"),r.getString("student_no"),r.getString("name"),r.getString("major"),r.getString("class_name")); }
    public Student insert(Student x) {
        try(Connection c=database.open(); PreparedStatement p=c.prepareStatement("INSERT INTO student(student_no,name,major,class_name) VALUES(?,?,?,?) RETURNING id")) {
            p.setString(1,x.studentNo());p.setString(2,x.name());p.setString(3,x.major());p.setString(4,x.className());
            try(ResultSet r=p.executeQuery()) { if(!r.next()) throw new SQLException("no returned id");return new Student(r.getLong(1),x.studentNo(),x.name(),x.major(),x.className()); }
        } catch(SQLException e) {throw failure(e);}
    }
    public Optional<Student> findById(long id) {
        try(Connection c=database.open(); PreparedStatement p=c.prepareStatement("SELECT * FROM student WHERE id=?")) {p.setLong(1,id); try(ResultSet r=p.executeQuery()){return r.next()?Optional.of(read(r)):Optional.empty();}}
        catch(SQLException e){throw failure(e);}
    }
    public List<Student> search(String keyword) {
        // instr 是字面子串，不将 %/_ 当通配符。
        try(Connection c=database.open(); PreparedStatement p=c.prepareStatement("SELECT * FROM student WHERE instr(student_no,?)>0 OR instr(name,?)>0 OR instr(major,?)>0 ORDER BY student_no")) {
            p.setString(1,keyword);p.setString(2,keyword);p.setString(3,keyword); List<Student> out=new ArrayList<>();try(ResultSet r=p.executeQuery()){while(r.next())out.add(read(r));}return List.copyOf(out);
        }catch(SQLException e){throw failure(e);}
    }
    public Student update(Student x) {
        try(Connection c=database.open(); PreparedStatement p=c.prepareStatement("UPDATE student SET name=?,major=?,class_name=? WHERE id=?")){p.setString(1,x.name());p.setString(2,x.major());p.setString(3,x.className());p.setLong(4,x.id());if(p.executeUpdate()!=1)throw new BusinessException("NOT_FOUND","学生不存在");return x;}catch(SQLException e){throw failure(e);}
    }
    public void delete(long id) {
        try(Connection c=database.open(); PreparedStatement p=c.prepareStatement("DELETE FROM student WHERE id=?")){p.setLong(1,id);if(p.executeUpdate()!=1)throw new BusinessException("NOT_FOUND","学生不存在");}catch(SQLException e){throw failure(e);}
    }
}
