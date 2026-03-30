<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="domain.FinAsset"%>
<%@ page import="domain.Tiker"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Финансовые инструменты"/>
</jsp:include>

<h1 class="text-2xl font-bold mb-6">Финансовые инструменты</h1>

<div class="grid grid-cols-1 lg:grid-cols-3 gap-6">

    <div class="lg:col-span-2 bg-white p-6 rounded-xl shadow overflow-x-auto">
        <table class="w-full border-collapse table-auto">
            <thead>
                <tr class="bg-gray-200">
                    <th class="p-2">ID</th>
                    <th class="p-2">Tiker</th>
                    <th class="p-2">Регистрация</th>
                    <th class="p-2">Дата</th>
                    <th class="p-2">Эмитент</th>
                    <th class="p-2">Форма</th>
                    <th class="p-2">Номинал</th>
                    <th class="p-2">Кол-во</th>
                    <th></th>
                    <th></th>
                </tr>
            </thead>
            <tbody>

            <%
                List<FinAsset> list = (List<FinAsset>) request.getAttribute("assets");
                if (list != null) {
                    for (FinAsset f : list) {
            %>

                <tr class="border-b">
                    <td class="p-2"><%= f.getId() %></td>
                    <td class="p-2"><%= f.getTikerId() %></td>
                    <td class="p-2"><%= f.getRegistration() %></td>
                    <td class="p-2"><%= f.getDataRegistration() %></td>
                    <td class="p-2"><%= f.getEmitent() %></td>
                    <td class="p-2"><%= f.getFormIssue() %></td>
                    <td class="p-2"><%= f.getPrincipal() %></td>
                    <td class="p-2"><%= f.getAmount() %></td>

                    <td class="p-2">
                        <a href="<%= request.getContextPath() %>/editfinasset?id=<%= f.getId() %>" class="text-blue-600">
                            Редактировать
                        </a>
                    </td>

                    <td class="p-2">
                        <a href="<%= request.getContextPath() %>/deletefinasset?id=<%= f.getId() %>"
                           onclick="return confirm('Удалить?')"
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

        <form method="POST" action="<%= request.getContextPath() %>/finasset">

            <h2 class="text-xl mb-4">Добавить</h2>

            <select name="tikerId" class="w-full mb-3 px-2 border rounded h-[42px]">
                <%
                    List<Tiker> tikers = (List<Tiker>) request.getAttribute("tikers");
                    if (tikers != null) {
                        for (Tiker t : tikers) {
                %>
                    <option value="<%= t.getId() %>">
                        <%= t.getNameTiker() %>
                    </option>
                <%
                        }
                    }
                %>
            </select>

            <input name="registration" placeholder="Регистрация"
                   class="w-full mb-3 px-2 border rounded h-[42px]"/>

            <input type="date" name="dataRegistration"
                   class="w-full mb-3 px-2 border rounded h-[42px]"/>

            <input name="emitent" placeholder="Эмитент"
                   class="w-full mb-3 px-2 border rounded h-[42px]"/>

            <input name="formIssue" placeholder="Форма выпуска"
                   class="w-full mb-3 px-2 border rounded h-[42px]"/>

            <input name="principal" placeholder="Номинал"
                   class="w-full mb-3 px-2 border rounded h-[42px]"/>

            <input name="amount" placeholder="Количество"
                   class="w-full mb-3 px-2 border rounded h-[42px]"/>

            <button class="bg-blue-600 text-white px-4 py-2 rounded w-full">
                Добавить
            </button>

        </form>

    </div>

</div>

<jsp:include page="footer.jsp"/>