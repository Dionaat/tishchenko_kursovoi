<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="domain.FinAsset"%>
<%@ page import="domain.Tiker"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Редактирование"/>
</jsp:include>

<h1 class="text-2xl font-bold mb-6">Редактирование инструмента</h1>

<div class="grid grid-cols-1 lg:grid-cols-2 gap-6">

    <div class="bg-white p-6 rounded-xl shadow">
        <table class="w-full">
            <%
                List<FinAsset> list = (List<FinAsset>) request.getAttribute("assets");
                if (list != null) {
                    for (FinAsset f : list) {
            %>
                <tr class="border-b">
                    <td class="p-2"><%= f.getId() %></td>
                    <td class="p-2"><%= f.getEmitent() %></td>
                </tr>
            <%
                    }
                }
            %>
        </table>
    </div>

    <div class="bg-white p-6 rounded-xl shadow">

        <%
            FinAsset f = (FinAsset) request.getAttribute("assetEdit");
        %>

        <form method="POST" action="/editfinasset">

            <input type="hidden" name="id" value="<%= f.getId() %>"/>

            <input value="<%= f.getId() %>" readonly
                   class="w-full mb-3 p-2 border rounded bg-gray-100"/>

            <select name="tikerId" class="w-full mb-3 p-2 border rounded">
                <%
                    List<Tiker> tikers = (List<Tiker>) request.getAttribute("tikers");
                    if (tikers != null) {
                        for (Tiker t : tikers) {
                %>
                    <option value="<%= t.getId() %>"
                        <%= (t.getId() == f.getTikerId()) ? "selected" : "" %>>
                        <%= t.getNameTiker() %>
                    </option>
                <%
                        }
                    }
                %>
            </select>

            <input name="registration" value="<%= f.getRegistration() %>"
                   class="w-full mb-3 p-2 border rounded"/>

            <input name="dataRegistration" value="<%= f.getDataRegistration() %>"
                   class="w-full mb-3 p-2 border rounded"/>

            <input name="emitent" value="<%= f.getEmitent() %>"
                   class="w-full mb-3 p-2 border rounded"/>

            <input name="formIssue" value="<%= f.getFormIssue() %>"
                   class="w-full mb-3 p-2 border rounded"/>

            <input name="principal" value="<%= f.getPrincipal() %>"
                   class="w-full mb-3 p-2 border rounded"/>

            <input name="amount" value="<%= f.getAmount() %>"
                   class="w-full mb-3 p-2 border rounded"/>

            <button class="bg-blue-600 text-white px-4 py-2 rounded w-full">
                Сохранить
            </button>

            <a href="/finasset" class="block text-center mt-3 text-gray-600">
                Отмена
            </a>

        </form>

    </div>

</div>

<jsp:include page="footer.jsp"/>