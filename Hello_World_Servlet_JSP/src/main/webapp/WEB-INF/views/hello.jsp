<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hello World Result</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 760px;
            margin: 60px auto;
            padding: 24px;
            line-height: 1.6;
            color: #243247;
        }
        h1 { color: #16834a; }
        a { color: #155eef; }
    </style>
</head>
<body>
    <h1><c:out value="${message}" /></h1>
    <p>Congratulations! Your first Servlet has forwarded a request to a JSP page.</p>
    <p><a href="${pageContext.request.contextPath}/">Back to home</a></p>
</body>
</html>
