
package myPackage;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student-update")
public class StudentUpdateServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String idText = request.getParameter("studentId");
        String name = request.getParameter("fullName");
        String email = request.getParameter("email");
        String ageText = request.getParameter("age");
        String course = request.getParameter("course");

        try {
            if (idText == null || name == null || email == null
                    || ageText == null || course == null
                    || idText.trim().isEmpty()
                    || name.trim().isEmpty()
                    || email.trim().isEmpty()
                    || ageText.trim().isEmpty()
                    || course.trim().isEmpty()) {

                response.getWriter().println("All fields are required!");
                return;
            }

            int id = Integer.parseInt(idText);
            int age = Integer.parseInt(ageText);

            if (id <= 0 || age < 16 || age > 100) {
                response.getWriter().println("Invalid ID or Age!");
                return;
            }

            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                response.getWriter().println("Enter a valid email!");
                return;
            }

            if (!course.equals("Java")
                    && !course.equals("Python")
                    && !course.equals("Web Development")) {
                response.getWriter().println("Invalid course!");
                return;
            }

            Student student = new Student(
                    id, name.trim(), email.trim(), age, course);

            boolean updated = dao.updateStudent(student);

            if (updated) {
                response.sendRedirect("students");
            } else {
                response.getWriter().println("Student ID not found!");
            }

        } catch (NumberFormatException e) {
            response.getWriter().println("Invalid Student ID or Age!");
        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                response.getWriter().println(
                        "This email is already registered!");
            } else {
                throw new ServletException("Database update failed!", e);
            }
        }
    }
}
