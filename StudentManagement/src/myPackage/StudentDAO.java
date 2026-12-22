
package myPackage;

import java.sql.*;

public class StudentDAO {

    public void addStudent(Student s) {

        String sql = "INSERT INTO students (full_name, email, phone, age, course_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getFullName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPhone());
            ps.setInt(4, s.getAge());
            ps.setInt(5, s.getCourseId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\n+----------------------------------+");
                System.out.println("|     STUDENT ADDED SUCCESSFULLY   |");
                System.out.println("+----------------------------------+");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void getAllStudents() {

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n+--------------------------------------------------------------------------+");
            System.out.println("|                           ALL STUDENTS                                  |");
            System.out.println("+------+-----------------+--------------------------------+------+");
            System.out.printf("| %-4s | %-15s | %-30s | %-4s |%n",
                    "ID", "NAME", "EMAIL", "AGE");
            System.out.println("+------+-----------------+--------------------------------+------+");

            while (rs.next()) {

                System.out.printf("| %-4d | %-15s | %-30s | %-4d |%n",
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getInt("age"));
            }

            System.out.println("+------+-----------------+--------------------------------+------+");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void findById(int id) {

        String sql = "SELECT * FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\n+------+-----------------+--------------------------------+------+");
                    System.out.printf("| %-4s | %-15s | %-30s | %-4s |%n",
                            "ID", "NAME", "EMAIL", "AGE");
                    System.out.println("+------+-----------------+--------------------------------+------+");

                    System.out.printf("| %-4d | %-15s | %-30s | %-4d |%n",
                            rs.getInt("student_id"),
                            rs.getString("full_name"),
                            rs.getString("email"),
                            rs.getInt("age"));

                    System.out.println("+------+-----------------+--------------------------------+------+");

                } else {
                    System.out.println("Student Not Found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void updateStudent(int id, String name, String email,
                              String phone, int age, int courseId) {

        String sql = "UPDATE students SET full_name=?, email=?, phone=?, age=?, course_id=? WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setInt(4, age);
            ps.setInt(5, courseId);
            ps.setInt(6, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\n+----------------------------------+");
                System.out.println("|    STUDENT UPDATED SUCCESSFULLY  |");
                System.out.println("+----------------------------------+");
            } else {
                System.out.println("Student Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\n+----------------------------------+");
                System.out.println("|    STUDENT DELETED SUCCESSFULLY  |");
                System.out.println("+----------------------------------+");
            } else {
                System.out.println("Student Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
