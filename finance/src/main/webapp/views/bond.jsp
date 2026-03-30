<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="domain.Bond"%>
<%@ page import="domain.FinAsset"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Облигации"/>
</jsp:include>

<h1 class="text-2xl font-bold mb-6">Облигации</h1>

<div class="grid grid-cols-1 lg:grid-cols-3 gap-6">

    <div class="lg:col-span-2 bg-white p-6 rounded-xl shadow">
        <table class="w-full border-collapse">
            <thead>
                <tr class="bg-gray-200">
                    <th class="p-2">ID</th>
                    <th class="p-2">FinAsset</th>
                    <th class="p-2">Дата погашения</th>
                    <th class="p-2">Кол-во купонов</th>
                    <th class="p-2">Ставка</th>
                    <th></th>
                    <th></th>
                </tr>
            </thead>
            <tbody>

            <%
                List<Bond> list = (List<Bond>) request.getAttribute("bonds");
                if (list != null) {
                    for (Bond b : list) {
            %>

                <tr class="border-b">
                    <td class="p-2"><%= b.getId() %></td>
                    <td class="p-2"><%= b.getFinAssetId() %></td>
                    <td class="p-2"><%= b.getDataRepayment() %></td>
                    <td class="p-2"><%= b.getCouponsAmount() %></td>
                    <td class="p-2"><%= b.getCouponsRate() %></td>

                    <td class="p-2">
                        <a href="<%= request.getContextPath() %>/editbond?id=<%= b.getId() %>" class="text-blue-600">
                            Редактировать
                        </a>
                    </td>

                    <td class="p-2">
                        <a href="<%= request.getContextPath() %>/deletebond?id=<%= b.getId() %>"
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

        <form method="POST" action="<%= request.getContextPath() %>/bond">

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

            <input type="date" name="dataRepayment"
                   class="w-full mb-3 px-2 border rounded h-[42px]"/>

            <input name="couponsAmount" placeholder="Количество купонов"
                   class="w-full mb-3 px-2 border rounded h-[42px]"/>

            <input name="couponsRate" placeholder="Ставка"
                   class="w-full mb-3 px-2 border rounded h-[42px]"/>

            <button type="submit" class="bg-blue-600 text-white px-4 py-2 rounded w-full">
                Добавить
            </button>

        </form>

    </div>

</div>

<jsp:include page="footer.jsp"/>