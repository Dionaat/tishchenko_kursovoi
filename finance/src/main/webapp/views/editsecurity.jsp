<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="domain.Security"%>
<%@ page import="domain.FinAsset"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Редактирование"/>
</jsp:include>

<h1 class="text-2xl font-bold mb-6">Редактирование акции</h1>

<div class="grid grid-cols-1 lg:grid-cols-2 gap-6">

    <div class="bg-white p-6 rounded-xl shadow">
        <table class="w-full">
            <%
                List<Security> list = (List<Security>) request.getAttribute("securities");
                if (list != null) {
                    for (Security s : list) {
            %>
                <tr class="border-b">
                    <td class="p-2"><%= s.getId() %></td>
                    <td class="p-2"><%= s.getFinAssetId() %></td>
                </tr>
            <%
                    }
                }
            %>
        </table>
    </div>

    <div class="bg-white p-6 rounded-xl shadow">

        <%
            Security s = (Security) request.getAttribute("securityEdit");
        %>

        <form method="POST" action="<%= request.getContextPath() %>/editsecurity">

            <input type="hidden" name="id" value="<%= s.getId() %>"/>

            <input value="<%= s.getId() %>" readonly
                   class="w-full mb-3 p-2 border rounded bg-gray-100"/>

            <select name="finAssetId" class="w-full mb-3 p-2 border rounded">
                <%
                    List<FinAsset> assets = (List<FinAsset>) request.getAttribute("assets");
                    if (assets != null) {
                        for (FinAsset f : assets) {
                %>
                    <option value="<%= f.getId() %>"
                        <%= (f.getId() == s.getFinAssetId()) ? "selected" : "" %>>
                        <%= f.getId() %>
                    </option>
                <%
                        }
                    }
                %>
            </select>

            <input name="dateAccommodation" value="<%= s.getDateAccommodation() %>"
                   class="w-full mb-3 p-2 border rounded"/>

            <input name="dateReport" value="<%= s.getDateReport() %>"
                   class="w-full mb-3 p-2 border rounded"/>

            <button class="bg-blue-600 text-white px-4 py-2 rounded w-full">
                Сохранить
            </button>

            <a href="<%= request.getContextPath() %>/security" class="block text-center mt-3 text-gray-600">
                Отмена
            </a>

        </form>

    </div>

</div>

<jsp:include page="footer.jsp"/>