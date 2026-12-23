package in.springMv.repository;

import in.springMv.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class StudentRepository {

    private Map<Long, Student> studntDb;

    public StudentRepository() {
        studntDb = new HashMap<>();
    }

    public Student save(Student studentReq) {
        studntDb.put(studentReq.getId(), studentReq);
        return studentReq;
    }

    public Student findById(Long id) {
        return studntDb.get(id);
    }

    public List<Student> findAll() {
        return new ArrayList<>(studntDb.values());
    }

    public void deleteById(Long id) {
        studntDb.remove(id);
    }

    public boolean existsById(Long id) {
        return studntDb.containsKey(id);
    }
}