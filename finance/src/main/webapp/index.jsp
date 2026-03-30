<%@ page contentType="text/html; charset=UTF-8"%>

<jsp:include page="views/header.jsp">
    <jsp:param name="title" value="Главная"/>
</jsp:include>

<h1 class="text-3xl font-bold mb-8 text-center">
    Управление финансовыми инструментами
</h1>

<div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">

    <a href="<%= request.getContextPath() %>/tiker" class="block">
        <div class="bg-white rounded-xl shadow-md p-6 hover:shadow-xl transition">
            <h2 class="text-xl font-semibold mb-2">Тикеры</h2>
            <p class="text-gray-600">Управление биржевыми тикерами</p>
        </div>
    </a>

    <a href="<%= request.getContextPath() %>/finasset" class="block">
        <div class="bg-white rounded-xl shadow-md p-6 hover:shadow-xl transition">
            <h2 class="text-xl font-semibold mb-2">Финансовые инструменты</h2>
            <p class="text-gray-600">Общие данные по ценным бумагам</p>
        </div>
    </a>

    <a href="<%= request.getContextPath() %>/security" class="block">
        <div class="bg-white rounded-xl shadow-md p-6 hover:shadow-xl transition">
            <h2 class="text-xl font-semibold mb-2">Акции</h2>
            <p class="text-gray-600">Информация о размещении</p>
        </div>
    </a>

    <a href="<%= request.getContextPath() %>/bond" class="block">
        <div class="bg-white rounded-xl shadow-md p-6 hover:shadow-xl transition">
            <h2 class="text-xl font-semibold mb-2">Облигации</h2>
            <p class="text-gray-600">Купоны и погашения</p>
        </div>
    </a>

</div>

<jsp:include page="views/footer.jsp"/>