<%@ page contentType="text/html; charset=UTF-8"%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Логин</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>

<body class="bg-gray-100 flex items-center justify-center min-h-screen">

<div class="bg-white p-8 rounded-xl shadow w-full max-w-md">

    <h2 class="text-2xl font-bold mb-6 text-center">Вход в систему</h2>

    <%
        String error = request.getParameter("error");
        if ("1".equals(error)) {
    %>
        <p class="text-red-600 mb-4 text-center">Неверный логин или пароль</p>
    <%
        }
    %>

    <form method="POST" action="<%= request.getContextPath() %>/login">

        <input type="text" name="login" placeholder="Логин" required
               class="w-full mb-4 p-3 border rounded focus:outline-none focus:ring-2 focus:ring-blue-500"/>

        <input type="password" name="password" placeholder="Пароль" required
               class="w-full mb-6 p-3 border rounded focus:outline-none focus:ring-2 focus:ring-blue-500"/>

        <button class="w-full bg-blue-600 text-white py-2 rounded hover:bg-blue-700">
            Войти
        </button>

    </form>

</div>

</body>
</html>