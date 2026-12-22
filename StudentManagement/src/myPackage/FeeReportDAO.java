
package myPackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FeeReportDAO {

    // 1. Student Wise Fee Report
    public void getStudentFeeReport() {

        String sql = "SELECT s.student_id, s.full_name, " +
                     "c.course_name, c.fees, " +
                     "COALESCE(SUM(fp.amount), 0) AS total_paid, " +
                     "(c.fees - COALESCE(SUM(fp.amount), 0)) AS outstanding " +
                     "FROM students s " +
                     "JOIN courses c ON s.course_id = c.course_id " +
                     "LEFT JOIN fee_payments fp ON s.student_id = fp.student_id " +
                     "GROUP BY s.student_id, s.full_name, c.course_name, c.fees " +
                     "ORDER BY s.student_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n================ STUDENT FEE REPORT ================");

            System.out.printf("%-5s %-15s %-20s %12s %12s %12s%n",
                    "ID", "NAME", "COURSE", "FEES", "PAID", "BALANCE");

            System.out.println("--------------------------------------------------------------------------");

            while (rs.next()) {

                System.out.printf("%-5d %-15s %-20s %12.2f %12.2f %12.2f%n",
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getString("course_name"),
                        rs.getDouble("fees"),
                        rs.getDouble("total_paid"),
                        rs.getDouble("outstanding"));
            }

            System.out.println("--------------------------------------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    // 2. Payment Mode Report
    public void getPaymentModeReport() {

        String sql = "SELECT payment_mode, SUM(amount) AS total_collection " +
                     "FROM fee_payments " +
                     "GROUP BY payment_mode " +
                     "ORDER BY payment_mode";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== PAYMENT MODE REPORT ==========");

            System.out.printf("%-20s %15s%n",
                    "PAYMENT MODE", "COLLECTION");

            System.out.println("------------------------------------------");

            while (rs.next()) {

                System.out.printf("%-20s %15.2f%n",
                        rs.getString("payment_mode"),
                        rs.getDouble("total_collection"));
            }

            System.out.println("------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    // 3. Search Fee Report By Student ID
    public void searchStudentFeeReport(int studentId) {

        String sql = "SELECT s.student_id, s.full_name, " +
                     "c.course_name, c.fees, " +
                     "COALESCE(SUM(fp.amount), 0) AS total_paid, " +
                     "(c.fees - COALESCE(SUM(fp.amount), 0)) AS outstanding " +
                     "FROM students s " +
                     "JOIN courses c ON s.course_id = c.course_id " +
                     "LEFT JOIN fee_payments fp ON s.student_id = fp.student_id " +
                     "WHERE s.student_id = ? " +
                     "GROUP BY s.student_id, s.full_name, c.course_name, c.fees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\n========== STUDENT FEE DETAILS ==========");

                    System.out.printf("%-5s %-15s %-20s %12s %12s %12s%n",
                            "ID", "NAME", "COURSE", "FEES", "PAID", "BALANCE");

                    System.out.printf("%-5d %-15s %-20s %12.2f %12.2f %12.2f%n",
                            rs.getInt("student_id"),
                            rs.getString("full_name"),
                            rs.getString("course_name"),
                            rs.getDouble("fees"),
                            rs.getDouble("total_paid"),
                            rs.getDouble("outstanding"));

                } else {
                    System.out.println("Student Fee Record Not Found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
