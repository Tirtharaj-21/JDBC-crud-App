package dao;

import model.Student;
import java.util.List;

public interface StudentDAO {

    void insertStudent(Student student);
    List<Student> getAllStudents();
    void updateStudent(Student student);
    void deleteStudent(int id);
}
