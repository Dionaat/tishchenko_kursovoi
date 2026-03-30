<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="domain.Tiker"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Тикеры"/>
</jsp:include>

<h1 class="text-2xl font-bold mb-6">Тикеры</h1>

<div class="grid grid-cols-1 lg:grid-cols-3 gap-6">

    <div class="lg:col-span-2 bg-white p-6 rounded-xl shadow">
        <table class="w-full border-collapse">
            <thead>
                <tr class="bg-gray-200">
                    <th class="p-2 text-left">ID</th>
                    <th class="p-2 text-left">Тикер</th>
                    <th class="p-2 text-left">Биржа</th>
                    <th></th>
                    <th></th>
                </tr>
            </thead>
            <tbody>

            <%
                List<Tiker> list = (List<Tiker>) request.getAttribute("tikers");
                if (list != null) {
                    for (Tiker t : list) {
            %>

                <tr class="border-b">
                    <td class="p-2"><%= t.getId() %></td>
                    <td class="p-2"><%= t.getNameTiker() %></td>
                    <td class="p-2"><%= t.getDealPlace() %></td>

                    <td class="p-2">
                        <a href="<%= request.getContextPath() %>/edittiker?id=<%= t.getId() %>" class="text-blue-600">
                            Редактировать
                        </a>
                    </td>

                    <td class="p-2">
                        <a href="<%= request.getContextPath() %>/deletetiker?id=<%= t.getId() %>"
                           onclick="return confirm('Удалить запись?')"
                           class="text-red-600">
                            Удалить
                        </a>
                    </td>
                </tr>

            <%
                    }
                }
            %>

            </tbody>
        </table>
    </div>

    <div class="bg-white p-6 rounded-xl shadow">

        <form method="POST" action="<%= request.getContextPath() %>/tiker">

            <h2 class="text-xl mb-4">Добавить</h2>

            <input type="text" name="nameTiker"
                   placeholder="Тикер"
                   class="w-full mb-3 p-2 border rounded"/>

            <input type="text" name="dealPlace"
                   placeholder="Биржа"
                   class="w-full mb-3 p-2 border rounded"/>

            <button class="bg-blue-600 text-white px-4 py-2 rounded w-full">
                Добавить
            </button>

        </form>

    </div>

</div>

<jsp:include page="footer.jsp"/>