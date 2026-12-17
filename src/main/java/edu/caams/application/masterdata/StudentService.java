package edu.caams.application.masterdata;
import edu.caams.application.auth.SessionContext;
import edu.caams.domain.account.Role;
import edu.caams.domain.student.*;
import edu.caams.domain.shared.BusinessException;
import java.util.List;
public final class StudentService {
    private final StudentRepository repository;
    private final SessionContext session;
    public StudentService(StudentRepository repository,SessionContext session) { this.repository=repository; this.session=session; }
    public Student addStudent(String no,String name,String major,String className) { session.require(Role.ACADEMIC_STAFF); return repository.insert(new Student(0,no,name,major,className)); }
    public List<Student> search(String keyword) { session.require(Role.ACADEMIC_STAFF); return repository.search(keyword==null?"":keyword.trim()); }
    public Student updateStudent(long id,String name,String major,String className) { session.require(Role.ACADEMIC_STAFF); return repository.update(repository.findById(id).orElseThrow(()->new BusinessException("NOT_FOUND","学生不存在")).withDetails(name,major,className)); }
    public void deleteStudent(long id) { session.require(Role.ACADEMIC_STAFF); repository.delete(id); }
}
