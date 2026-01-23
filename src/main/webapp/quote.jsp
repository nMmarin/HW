<%
String category = request.getParameter("cat");

String quote = "Выберите категорию";

if ("education".equals(category)) {
    quote = "Учение — свет, а неучение — тьма";
} else if ("life".equals(category)) {
    quote = "Жизнь — это движение";
} else if ("history".equals(category)) {
    quote = "История учит только тех, кто хочет учиться";
}
%>

<html>
<head>
    <title>Цитаты</title>
</head>
<body>
    <h1>Цитаты</h1>

    <form method="get">
        <select name="cat">
            <option value="education">Образование</option>
            <option value="life">Личное развитие</option>
            <option value="history">История</option>
        </select>
        <button>Показать</button>
    </form>

    <h3><%= quote %></h3>

    <a href="time.jsp">Время</a>
</body>
</html>
