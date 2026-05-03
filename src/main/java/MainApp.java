import dao.StudentDAO;
import dao.StudentDAOImpl;
import model.Student;

import java.util.List;

public class MainApp {

        public static void main(String[] args) {

            StudentDAO dao = new StudentDAOImpl();

            // Insert
            dao.insertStudent(new Student(102, "Rahul", "rahul@gmail.com"));

            // Read
            List<Student> students = dao.getAllStudents();
            for (Student s : students) {
                System.out.println(s.getId() + " " + s.getName() + " " + s.getEmail());
            }

            // Update
            dao.updateStudent(new Student(102, "Rohan", "rohan@gmail.com"));

            // Delete
           // dao.deleteStudent(101);
        }
}
