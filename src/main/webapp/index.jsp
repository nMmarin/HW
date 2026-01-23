<%@ page import="java.io.File" %>
<html>
<head>
    <title>Видео сервер</title>
</head>
<body>
<h1>🎬 Видео сервер</h1>

<h2>Загрузка видео</h2>
<form action="upload" method="post" enctype="multipart/form-data">
    <input type="file" name="video">
    <button type="submit">Загрузить</button>
</form>

<h2>Доступные видео</h2>
<ul>
<%
    File dir = new File(application.getRealPath("/videos"));
    if (dir.exists()) {
        for (File f : dir.listFiles()) {
            if (f.isFile()) {
%>
    <li>
        <a href="video/<%= f.getName() %>"><%= f.getName() %></a>
    </li>
<%
            }
        }
    }
%>
</ul>

</body>
</html>
