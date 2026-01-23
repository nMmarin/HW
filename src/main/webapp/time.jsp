<%@ page import="java.time.*" %>
<html>
<head>
    <title>Текущее время</title>
</head>
<body>
    <h1>Текущая дата и время</h1>

    <p><b>Дата:</b> <%= LocalDate.now() %></p>
    <p><b>Время:</b> <%= LocalTime.now() %></p>

    <hr>
    <a href="quote.jsp">Цитаты</a>
</body>
</html>
