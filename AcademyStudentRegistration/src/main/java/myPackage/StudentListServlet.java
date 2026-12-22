
package myPackage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        try {
            List<Student> students = dao.getStudents(keyword);

            request.setAttribute("students", students);
            request.setAttribute("keyword",
                    keyword == null ? "" : keyword);

            request.getRequestDispatcher("/students.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Unable to fetch students", e);
        }
    }
}
