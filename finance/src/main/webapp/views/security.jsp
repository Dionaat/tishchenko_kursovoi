<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="domain.Security"%>
<%@ page import="domain.FinAsset"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Акции"/>
</jsp:include>

<h1 class="text-2xl font-bold mb-6">Акции</h1>

<div class="grid grid-cols-1 lg:grid-cols-3 gap-6">

    <div class="lg:col-span-2 bg-white p-6 rounded-xl shadow">
        <table class="w-full border-collapse">
            <thead>
                <tr class="bg-gray-200">
                    <th class="p-2">ID</th>
                    <th class="p-2">FinAsset</th>
                    <th class="p-2">Дата размещения</th>
                    <th class="p-2">Дата отчета</th>
                    <th></th>
                    <th></th>
                </tr>
            </thead>
            <tbody>

            <%
                List<Security> list = (List<Security>) request.getAttribute("securities");
                if (list != null) {
                    for (Security s : list) {
            %>

                <tr class="border-b">
                    <td class="p-2"><%= s.getId() %></td>
                    <td class="p-2"><%= s.getFinAssetId() %></td>
                    <td class="p-2"><%= s.getDateAccommodation() %></td>
                    <td class="p-2"><%= s.getDateReport() %></td>

                    <td class="p-2">
                        <a href="<%= request.getContextPath() %>/editsecurity?id=<%= s.getId() %>" class="text-blue-600">
                            Редактировать
                        </a>
                    </td>

                    <td class="p-2">
                        <a href="<%= request.getContextPath() %>/deletesecurity?id=<%= s.getId() %>"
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

        <form method="POST" action="<%= request.getContextPath() %>/security">

            <h2 class="text-xl mb-4">Добавить</h2>

            <select name="finAssetId" class="w-full mb-3 p-2 border rounded">
                <%
                    List<FinAsset> assets = (List<FinAsset>) request.getAttribute("assets");
                    if (assets != null) {
                        for (FinAsset f : assets) {
                %>
                    <option value="<%= f.getId() %>">
                        <%= f.getId() %>
                    </option>
                <%
                        }
                    }
                %>
            </select>

            <input name="dateAccommodation" placeholder="Дата размещения"
                   class="w-full mb-3 p-2 border rounded"/>

            <input name="dateReport" placeholder="Дата отчета"
                   class="w-full mb-3 p-2 border rounded"/>

            <button class="bg-blue-600 text-white px-4 py-2 rounded w-full">
                Добавить
            </button>

        </form>

    </div>

</div>

<jsp:include page="footer.jsp"/>