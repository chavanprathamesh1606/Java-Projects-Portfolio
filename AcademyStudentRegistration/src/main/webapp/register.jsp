
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Registration</title>
</head>
<body>

<h2>Academy Student Registration</h2>

<form action="register" method="post">

    Full Name:
    <input type="text" name="fullName" required>
    <br><br>

    Email:
    <input type="email" name="email" required>
    <br><br>

    Age:
    <input type="number" name="age" min="16" max="100" required>
    <br><br>

    Course:
    <select name="course" required>
        <option value="">Select Course</option>
        <option value="Java">Java</option>
        <option value="Python">Python</option>
        <option value="Web Development">Web Development</option>
    </select>

    <br><br>

    <button type="submit">Register Student</button>

</form>

</body>
</html>
