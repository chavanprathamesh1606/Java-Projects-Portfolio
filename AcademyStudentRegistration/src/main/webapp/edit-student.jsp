
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Student</title>
</head>
<body>

    <h2>Edit Student Details</h2>

    <form action="student-update" method="post">

        <input type="hidden" name="studentId"
               value="<c:out value='${student.studentId}'/>">

        Full Name:
        <input type="text" name="fullName"
               value="<c:out value='${student.fullName}'/>"
               required>
        <br><br>

        Email:
        <input type="email" name="email"
               value="<c:out value='${student.email}'/>"
               required>
        <br><br>

        Age:
        <input type="number" name="age"
               value="<c:out value='${student.age}'/>"
               min="16" max="100" required>
        <br><br>

        Course:
        <select name="course" required>
            <option value="Java"
                ${student.course == 'Java' ? 'selected' : ''}>Java</option>

            <option value="Python"
                ${student.course == 'Python' ? 'selected' : ''}>Python</option>

            <option value="Web Development"
                ${student.course == 'Web Development' ? 'selected' : ''}>Web Development</option>
        </select>

        <br><br>

        <button type="submit">Update Student</button>

    </form>

    <br>
    <a href="students">Back to Student Directory</a>

</body>
</html>
