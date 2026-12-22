
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="myPackage.DBConnection" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>
</head>
<body>

<h2>Registered Students</h2>

<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>Full Name</th>
        <th>Email</th>
        <th>Age</th>
        <th>Course</th>
    </tr>

<%
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement("SELECT * FROM student");
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
%>
    <tr>
        <td><%= rs.getInt("student_id") %></td>
        <td><%= rs.getString("full_Name") %></td>
        <td><%= rs.getString("email") %></td>
        <td><%= rs.getInt("age") %></td>
        <td><%= rs.getString("course") %></td>
    </tr>
<%
        }
    } catch (Exception e) {
%>
    <tr>
        <td colspan="5">Error: <%= e.getMessage() %></td>
    </tr>
<%
    }
%>

</table>

<br>
<a href="register.jsp">Register New Student</a>

</body>
</html>
