<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Вхід у систему</title>
</head>
<body>
<form action="hello" method="post">
    <label>Ім'я:</label>
    <input type="text" name="user"><br>

    <label>Вік:</label>
    <input type="text" name="age"><br>

    <button type="submit">Відправити через POST</button>

</form>
<%
    String error = (String) session.getAttribute("error");
    if (error != null) {
        out.print("<p style='color:red'>" + error + "</p>");
        session.removeAttribute("error"); // Видаляємо, щоб не мозолило очі після оновлення
    }
%>
</body>
</html>