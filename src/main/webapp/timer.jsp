<html>
<head>
    <title>Таймер</title>
</head>
<body>
    <h1>Таймер обратного отсчёта</h1>

    <form method="get">
        <input type="number" name="seconds" placeholder="Введите секунды">
        <button>Запустить</button>
    </form>

    <%
        String s = request.getParameter("seconds");
        if (s != null) {
            int sec = Integer.parseInt(s);
    %>
        <p>Таймер запущен на <b><%= sec %></b> секунд</p>
    <%
        }
    %>
</body>
</html>
