
package myPackage;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student-form")
public class StudentFormServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String idText = request.getParameter("id");

        try {
            if (idText == null || idText.trim().isEmpty()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Student ID is required!");
                return;
            }

            int id = Integer.parseInt(idText);

            if (id <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid Student ID!");
                return;
            }

            Student student = dao.getStudentById(id);

            if (student == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Student not found!");
                return;
            }

            request.setAttribute("student", student);

            request.getRequestDispatcher("/edit-student.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid Student ID!");
        } catch (SQLException e) {
            throw new ServletException("Database error!", e);
        }
    }
}
