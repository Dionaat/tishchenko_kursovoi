<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="domain.Tiker"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Редактирование"/>
</jsp:include>

<h1 class="text-2xl font-bold mb-6">Редактирование тикера</h1>

<div class="grid grid-cols-1 lg:grid-cols-2 gap-6">

    <div class="bg-white p-6 rounded-xl shadow">
        <table class="w-full border-collapse">
            <thead>
                <tr class="bg-gray-200">
                    <th class="p-2">ID</th>
                    <th class="p-2">Тикер</th>
                    <th class="p-2">Биржа</th>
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
                </tr>

            <%
                    }
                }
            %>

            </tbody>
        </table>
    </div>

    <div class="bg-white p-6 rounded-xl shadow">

        <%
            Tiker t = (Tiker) request.getAttribute("tikerEdit");
        %>

        <form method="POST" action="/edittiker">

            <input type="hidden" name="id" value="<%= t.getId() %>"/>

            <input value="<%= t.getId() %>" readonly
                   class="w-full mb-3 p-2 border rounded bg-gray-100"/>

            <input type="text" name="nameTiker"
                   value="<%= t.getNameTiker() %>"
                   class="w-full mb-3 p-2 border rounded"/>

            <input type="text" name="dealPlace"
                   value="<%= t.getDealPlace() %>"
                   class="w-full mb-3 p-2 border rounded"/>

            <button class="bg-blue-600 text-white px-4 py-2 rounded w-full">
                Сохранить
            </button>

            <a href="/tiker" class="block text-center mt-3 text-gray-600">
                Отмена
            </a>

        </form>

    </div>

</div>

<jsp:include page="footer.jsp"/>