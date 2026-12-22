
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Directory</title>
</head>
<body>

    <h2>Student Directory</h2>

    <!-- Search Form -->
    <form action="students" method="get">

        <input type="text"
               name="keyword"
               placeholder="Search by name or course"
               value="<c:out value='${keyword}'/>">

        <button type="submit">Search</button>

        <a href="students">Show All</a>

    </form>

    <br>

    <table border="1" cellpadding="10">

        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Email</th>
            <th>Age</th>
            <th>Course</th>
            <th>Actions</th>
        </tr>

        <c:forEach var="s" items="${students}">

            <tr>
                <td><c:out value="${s.studentId}"/></td>
                <td><c:out value="${s.fullName}"/></td>
                <td><c:out value="${s.email}"/></td>
                <td><c:out value="${s.age}"/></td>
                <td><c:out value="${s.course}"/></td>

                <td>

                    <!-- Edit -->
                    <a href="student-form?id=${s.studentId}">
                        Edit
                    </a>

                    |

                    <!-- Delete using POST -->
                    <form action="student-delete" method="post"
                          style="display:inline;"
                          onsubmit="return confirm('Are you sure you want to delete this student?');">

                        <input type="hidden" name="studentId"
                               value="<c:out value='${s.studentId}'/>">

                        <button type="submit">Delete</button>

                    </form>

                </td>
            </tr>

        </c:forEach>

        <c:if test="${empty students}">
            <tr>
                <td colspan="6">No students found!</td>
            </tr>
        </c:if>

    </table>

    <br>

    <a href="register.jsp">Register New Student</a>

</body>
</html>
