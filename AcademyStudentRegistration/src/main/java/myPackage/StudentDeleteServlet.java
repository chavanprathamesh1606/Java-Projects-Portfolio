
package myPackage;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student-delete")
public class StudentDeleteServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String idText = request.getParameter("studentId");

        try {
            if (idText == null || idText.trim().isEmpty()) {
                response.getWriter().println("Student ID is required!");
                return;
            }

            int id = Integer.parseInt(idText);

            if (id <= 0) {
                response.getWriter().println("Invalid Student ID!");
                return;
            }

            boolean deleted = dao.deleteStudent(id);

            if (deleted) {
                response.sendRedirect("students");
            } else {
                response.getWriter().println("Student ID not found!");
            }

        } catch (NumberFormatException e) {
            response.getWriter().println("Invalid Student ID!");
        } catch (SQLException e) {
            throw new ServletException("Unable to delete student!", e);
        }
    }
}
