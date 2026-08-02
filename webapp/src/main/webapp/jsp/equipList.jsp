<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.Vector" %>
<html>
<head><title>設備アラート一覧</title></head>
<body>
<h1>設備アラート一覧（<%= request.getParameter("linecd") %>）</h1>
<table border="1">
<tr><th>設備番号</th><th>種別</th><th>アラート</th><th>日付</th></tr>
<%
Vector rows = (Vector) request.getAttribute("equipRows");
for (int i = 0; i < rows.size(); i++) {
    Vector row = (Vector) rows.elementAt(i);
%>
<tr>
<td><%= row.elementAt(0) %></td>
<td><%= row.elementAt(1) %></td>
<td><%= row.elementAt(2) %></td>
<td><%= row.elementAt(3) %></td>
</tr>
<%
}
%>
</table>
</body>
</html>
