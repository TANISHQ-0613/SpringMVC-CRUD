package in.springMv.service;

import in.springMv.entity.Student;
import in.springMv.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studReq) {
        return studentRepository.save(studReq);
    }

    public Student getStudent(Long id) {
        return studentRepository.findById(id);
    }

    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    // UPDATE
    public Student updateStudent(Long id, Student studReq) {

        Student existingStudent = studentRepository.findById(id);

        if (existingStudent == null) {
            return null;
        }

        existingStudent.setName(studReq.getName());
        existingStudent.setEmail(studReq.getEmail());

        return studentRepository.save(existingStudent);
    }

    // DELETE
    public boolean deleteStudent(Long id) {

        if (!studentRepository.existsById(id)) {
            return false;
        }

        studentRepository.deleteById(id);

        return true;
    }
}