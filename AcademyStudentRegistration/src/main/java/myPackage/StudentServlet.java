
package myPackage;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class StudentServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("fullName");
        String email = request.getParameter("email");
        String ageText = request.getParameter("age");
        String course = request.getParameter("course");

        try {

            if (name == null || name.trim().isEmpty()
                    || email == null || email.trim().isEmpty()
                    || ageText == null || ageText.trim().isEmpty()
                    || course == null || course.trim().isEmpty()) {

                response.getWriter().println("All fields are required!");
                return;
            }

            int age = Integer.parseInt(ageText);

            if (age < 16 || age > 100) {
                response.getWriter().println(
                    "Age must be between 16 and 100!");
                return;
            }

            Student student = new Student(name, email, age, course);

            if (dao.insertStudent(student)) {
                response.sendRedirect("student-list.jsp");
            }

        } catch (NumberFormatException e) {

            response.getWriter().println("Please enter a valid age!");

        } catch (SQLException e) {

            response.getWriter().println(
                "Database error: " + e.getMessage());
        }
    }
}
