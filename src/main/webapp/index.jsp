<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
    <title>Arrival</title>
</head>
<body>

<style>
    body {
        background-image: url('${pageContext.request.contextPath}/images/HelloPage.jpg');
        background-size: 100% 100%;
        background-position: center;
        background-repeat: no-repeat;
        background-attachment: fixed;

        margin: 0;
        padding: 0;
        min-height: 100vh;
    }

    .content {
        background-color: rgba(0, 0, 0, 0.6);
        color: white;
        padding: 20px;
        border-radius: 10px;
    }
</style>

<h1>Пролог</h1>
<h3>На Земле неожиданно появляются 12 неземных кораблей, зависших в разных точках планеты . Чтобы понять цель визита
пришельцев, военные привлекают профессора лингвистики Луизу Бэнкс и физика-теоретика Яна Доннели.
   Их задача — отправиться к одному из кораблей в Монтане и установить контакт с инопланетной цивилизацией, которую
люди назвали гептаподами</h3>


<form action="start" method="post">
    <label for="playerName">"Введите ваш Никнейм"</label><br>
    <input type="text" id="playerName" name="playerName"
    placeholder="Введите ваш никнейм" required
        value="${sessionScope.playerName != null ? sessionScope.playerName : ''}"><br>

    <button type="submit">Начать приключение</button>
</form>

</body>
</html>