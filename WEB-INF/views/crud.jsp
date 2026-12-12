<%@ page contentType="text/html;charset=UTF-8"
         import="java.util.*,com.hospital.util.Html" %>

<%
String table = (String) request.getAttribute("table");
String key = (String) request.getAttribute("key");

String[] fields = (String[]) request.getAttribute("fields");

List<Map<String,Object>> rows =
    (List<Map<String,Object>>) request.getAttribute("rows");

Map<String,Object> edit =
    (Map<String,Object>) request.getAttribute("edit");

String url = request.getContextPath() + "/" + table;
%>

<!DOCTYPE html>
<html>
<head>
    <title><%= Html.e(table) %></title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<main>

    <a href="${pageContext.request.contextPath}/dashboard">
        Dashboard
    </a>

    <h1><%= Html.e(table.replace('_', ' ')) %></h1>

    <h2><%= edit == null ? "Add record" : "Edit record" %></h2>

    <!-- Add / Update Form -->

    <form method="post" action="<%= Html.e(url) %>">

        <input type="hidden"
               name="csrf"
               value="${sessionScope.csrf}">

        <input type="hidden"
               name="action"
               value="<%= edit == null ? "add" : "update" %>">

        <input type="hidden"
               name="id"
               value="<%= edit == null ? "" : Html.e(edit.get(key)) %>">

        <%
        for (String spec : fields) {

            String[] f = spec.split(":");

            String type = "text";

            // Traditional if-else instead of switch expression

            if ("d".equals(f[1])) {
                type = "date";
            }
            else if ("h".equals(f[1])) {
                type = "time";
            }
            else if ("i".equals(f[1]) || "n".equals(f[1])) {
                type = "number";
            }
        %>

        <label>
            <%= Html.e(f[0].replace('_', ' ')) %>

            <input
                name="<%= f[0] %>"
                type="<%= type %>"

                <%= "n".equals(f[1]) ? "step='0.01'" : "" %>

                value="<%= edit == null
                    ? ""
                    : Html.e(edit.get(f[0])) %>">
        </label>

        <%
        }
        %>

        <button type="submit">Save</button>

    </form>


    <!-- Records Table -->

    <h2>Records</h2>

    <div class="scroll">

        <table>

            <tr>
                <th>ID</th>

                <%
                for (String spec : fields) {
                %>

                    <th>
                        <%= Html.e(spec.split(":")[0]) %>
                    </th>

                <%
                }
                %>

                <th>Actions</th>
            </tr>


            <%
            for (Map<String,Object> row : rows) {
            %>

            <tr>

                <td>
                    <%= Html.e(row.get(key)) %>
                </td>

                <%
                for (String spec : fields) {
                %>

                    <td>
                        <%= Html.e(row.get(spec.split(":")[0])) %>
                    </td>

                <%
                }
                %>

                <td>

                    <!-- Edit -->

                    <a href="<%= Html.e(url) %>?id=<%= Html.e(row.get(key)) %>">
                        Edit
                    </a>


                    <!-- Delete -->

                    <form method="post"
                          action="<%= Html.e(url) %>">

                        <input type="hidden"
                               name="csrf"
                               value="${sessionScope.csrf}">

                        <input type="hidden"
                               name="action"
                               value="delete">

                        <input type="hidden"
                               name="id"
                               value="<%= Html.e(row.get(key)) %>">

                        <button type="submit">Delete</button>

                    </form>

                </td>

            </tr>

            <%
            }
            %>

        </table>

    </div>

</main>

</body>
</html>