
package myPackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // INSERT STUDENT
    public boolean insertStudent(Student student) throws SQLException {

        String sql = "INSERT INTO student(full_Name,email,age,course) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getFullName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getCourse());

            return ps.executeUpdate() > 0;
        }
    }

    // GET ALL STUDENTS AND SEARCH
    public List<Student> getStudents(String keyword) throws SQLException {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM student WHERE (? = '' OR full_Name LIKE ? OR course LIKE ?) ORDER BY student_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (keyword == null) {
                keyword = "";
            }

            keyword = keyword.trim();

            ps.setString(1, keyword);
            ps.setString(2, "%" + keyword + "%");
            ps.setString(3, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Student student = new Student(
                        rs.getInt("student_id"),
                        rs.getString("full_Name"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("course")
                    );

                    students.add(student);
                }
            }
        }

        return students;
    }

    // GET STUDENT BY ID
    public Student getStudentById(int studentId) throws SQLException {

        String sql = "SELECT * FROM student WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Student(
                        rs.getInt("student_id"),
                        rs.getString("full_Name"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("course")
                    );
                }
            }
        }

        return null;
    }

    // UPDATE STUDENT
    public boolean updateStudent(Student student) throws SQLException {

        String sql = "UPDATE student SET full_Name=?, email=?, age=?, course=? WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getFullName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getCourse());
            ps.setInt(5, student.getStudentId());

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE STUDENT
    public boolean deleteStudent(int studentId) throws SQLException {

        String sql = "DELETE FROM student WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            return ps.executeUpdate() > 0;
        }
    }
}
