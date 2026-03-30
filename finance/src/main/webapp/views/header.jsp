<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title><%= request.getParameter("title") != null ? request.getParameter("title") : "Finance App" %></title>

  
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100">


<header class="bg-gray-900 text-white">
    <div class="max-w-7xl mx-auto px-4">
        <div class="flex justify-between items-center h-16">

           
            <div class="text-xl font-bold">
                <a href="<%= request.getContextPath() %>/" class="hover:text-blue-400">
                    Финансовая система
                </a>
            </div>

           
<nav class="space-x-6">
    <a href="<%= request.getContextPath() %>/tiker" class="hover:text-blue-400">Тикеры</a>
    <a href="<%= request.getContextPath() %>/finasset" class="hover:text-blue-400">Финансовые инструменты</a>
    <a href="<%= request.getContextPath() %>/security" class="hover:text-blue-400">Акции</a>
    <a href="<%= request.getContextPath() %>/bond" class="hover:text-blue-400">Облигации</a>
</nav>

        </div>
    </div>
</header>


<div class="max-w-7xl mx-auto p-6">