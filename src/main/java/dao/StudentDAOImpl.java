package dao;

import model.Student;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
    public class StudentDAOImpl implements StudentDAO {

        @Override
        public void insertStudent(Student student) {

            String sql = "INSERT INTO student VALUES (?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, student.getId());
                ps.setString(2, student.getName());
                ps.setString(3, student.getEmail());

                ps.executeUpdate();
                System.out.println("Student Inserted");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override
        public List<Student> getAllStudents() {

            List<Student> list = new ArrayList<>();
            String sql = "SELECT * FROM student";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Student student = new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email")
                    );
                    list.add(student);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

            return list;
        }

        @Override
        public void updateStudent(Student student) {

            String sql = "UPDATE student SET name=?, email=? WHERE id=?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, student.getName());
                ps.setString(2, student.getEmail());
                ps.setInt(3, student.getId());

                ps.executeUpdate();
                System.out.println("Student Updated");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override
        public void deleteStudent(int id) {

            String sql = "DELETE FROM student WHERE id=?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);
                ps.executeUpdate();
                System.out.println("Student Deleted");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
