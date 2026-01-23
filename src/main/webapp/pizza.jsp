<html>
<head>
    <title>Заказ пиццы</title>
</head>
<body>
    <h1>🍕 Заказ пиццы</h1>

    <form method="post" action="pizza">
        <p>Выберите пиццу:</p>
        <select name="pizza">
            <option>Маргарита</option>
            <option>Четыре сыра</option>
            <option>Капричоза</option>
            <option>Гавайская</option>
        </select>

        <p>Топпинги:</p>
        <input type="checkbox" name="topping" value="Оливки"> Оливки<br>
        <input type="checkbox" name="topping" value="Каперсы"> Каперсы<br>
        <input type="checkbox" name="topping" value="Доп. сыр"> Дополнительный сыр<br>

        <p>Имя:</p>
        <input type="text" name="name">

        <p>Телефон:</p>
        <input type="text" name="phone">

        <p>Email:</p>
        <input type="email" name="email">

        <p>Адрес доставки:</p>
        <input type="text" name="address">

        <br><br>
        <button type="submit">Заказать</button>
    </form>
</body>
</html>
