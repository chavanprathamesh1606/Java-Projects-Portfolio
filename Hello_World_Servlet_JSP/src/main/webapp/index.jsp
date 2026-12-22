<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hello World - Servlet and JSP</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 760px;
            margin: 60px auto;
            padding: 24px;
            line-height: 1.6;
            color: #243247;
        }
        a {
            display: inline-block;
            padding: 10px 16px;
            background: #155eef;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }
    </style>
</head>
<body>
    <h1>Welcome to Servlet and JSP!</h1>
    <p>This is the home page of your first Maven web application.</p>
    <p><a href="${pageContext.request.contextPath}/hello">Open Hello Servlet</a></p>
</body>
</html>
