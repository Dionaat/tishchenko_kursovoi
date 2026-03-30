<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="domain.Bond"%>
<%@ page import="domain.FinAsset"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Редактирование"/>
</jsp:include>

<h1 class="text-2xl font-bold mb-6">Редактирование облигации</h1>

<div class="grid grid-cols-1 lg:grid-cols-2 gap-6">

    <div class="bg-white p-6 rounded-xl shadow">
        <table class="w-full">
            <%
                List<Bond> list = (List<Bond>) request.getAttribute("bonds");
                List<FinAsset> assets = (List<FinAsset>) request.getAttribute("assets");

                if (list != null) {
                    for (Bond b : list) {
                        String name = "";
                        for (FinAsset f : assets) {
                            if (f.getId() == b.getFinAssetId()) {
                                name = f.getEmitent();
                                break;
                            }
                        }
            %>
                <tr class="border-b">
                    <td class="p-2"><%= b.getId() %></td>
                    <td class="p-2"><%= name %></td>
                </tr>
            <%
                    }
                }
            %>
        </table>
    </div>

    <div class="bg-white p-6 rounded-xl shadow">

        <%
            Bond b = (Bond) request.getAttribute("bondEdit");
        %>

        <form method="POST" action="<%= request.getContextPath() %>/editbond">

            <input type="hidden" name="id" value="<%= b.getId() %>"/>

            <input value="<%= b.getId() %>" readonly
                   class="w-full mb-3 p-2 border rounded bg-gray-100"/>

            <select name="finAssetId" class="w-full mb-3 p-2 border rounded">
                <%
                    for (FinAsset f : assets) {
                %>
                    <option value="<%= f.getId() %>"
                        <%= (f.getId() == b.getFinAssetId()) ? "selected" : "" %>>
                        <%= f.getEmitent() %> | <%= f.getRegistration() %>
                    </option>
                <%
                    }
                %>
            </select>

            <input type="date" name="dataRepayment" value="<%= b.getDataRepayment() %>"
                   class="w-full mb-3 px-2 border rounded h-[42px]"/>

            <input name="couponsAmount" value="<%= b.getCouponsAmount() %>"
                   class="w-full mb-3 px-2 border rounded h-[42px]"/>

            <input name="couponsRate" value="<%= b.getCouponsRate() %>"
                   class="w-full mb-3 px-2 border rounded h-[42px]"/>

            <button class="bg-blue-600 text-white px-4 py-2 rounded w-full">
                Сохранить
            </button>

            <a href="<%= request.getContextPath() %>/bond" class="block text-center mt-3 text-gray-600">
                Отмена
            </a>

        </form>

    </div>

</div>

<jsp:include page="footer.jsp"/>