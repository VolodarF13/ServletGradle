<%@ page import="code.goit.example.User" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Welcome</title>
</head>
<body>
    <с:choose>
        <c:when test="${not empty user}">
            <h1>Привіт, ${user.name}!</h1>
            <p>Твій вік: ${user.age}</p>
        </c:when>
        <c:otherwise>
            <h1>Користувача не знайдено!</h1>
        </c:otherwise>
    </c:choose>
</body>
</html>