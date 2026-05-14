<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Прибытие</title>
</head>
<body>

<style>
    body {
        background-image: url('${pageContext.request.contextPath}/images/lose.jpg');
        background-size: cover;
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

<h1>Прибытие</h1>

<div>
    <p>Игрок: ${sessionScope.playerName}</p>
    <p>Сыграно игр: ${sessionScope.gamesPlayed !=null ? sessionScope.gamesPlayed : 0}</p>
</div>

<hr>

<h3>${step.text}</h3>


<c:choose>
    <c:when test="${not empty step.option1}">
        <form action="game" method="post">
            <input type="hidden" name="currentStep" value="${step.id}">

        <p>
            <input type="radio" name="answer" value="1" required>
            ${step.option1}
        </p>

        <p>
            <input type="radio" name="answer" value="2" required>
            ${step.option2}
        </p>

        <button type="submit">Ответить</button>

    </form>
</c:when>

<c:otherwise>


    <p>
        <a href="game?step=start">Играть снова</a>
        <a href="start">Начать сначала</a>
    </p>
</c:otherwise>
</c:choose>

<hr>

<div>
    <p>ID сессии: ${pageContext.session.id}</p>
    <p>Текущий шаг: ${step.id}</p>
</div>

</body>
</html>