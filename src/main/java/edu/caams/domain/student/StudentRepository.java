package edu.caams.domain.student;
import java.util.List;
import java.util.Optional;
public interface StudentRepository {
    Student insert(Student student);
    Optional<Student> findById(long id);
    List<Student> search(String keyword);
    Student update(Student student);
    void delete(long id);
}
