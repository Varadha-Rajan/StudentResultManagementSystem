<%@page import="java.util.List,java.util.Map" %>
<%
    List<Map<String,Object>> summary = (List<Map<String,Object>>) request.getAttribute("summary");
    String scaleName = (String) request.getAttribute("scaleName");
    String ctx = request.getContextPath();
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Grades Summary</title>
  <style>
    body{font-family:Arial, sans-serif;padding:18px;}
    table{border-collapse:collapse;width:100%;}
    th,td{border:1px solid #666;padding:8px;text-align:center;}
    th{background:#efefef;}
  </style>
</head>
<body>
  <h1>Grades Summary</h1>
  <p>Scale: <strong><%= scaleName %></strong></p>
  <p><a href="<%= ctx %>/reports/admin.csv">Download CSV</a></p>

  <table>
    <thead><tr><th>Subject</th><th>Semester</th><th>Avg GPA</th></tr></thead>
    <tbody>
      <% if (summary != null && !summary.isEmpty()) {
           for (Map<String,Object> r : summary) {
              String subject = (String) r.get("subject");
              Integer sem = (Integer) r.get("semester");
              Double avg = (Double) r.get("avgGPA");
      %>
        <tr>
          <td><%= subject %></td>
          <td><%= sem %></td>
          <td><%= avg != null ? String.format("%.2f", avg) : "0.00" %></td>
        </tr>
      <%   }
         } else { %>
        <tr><td colspan="3">No data</td></tr>
      <% } %>
    </tbody>
  </table>

  <p><a href="<%= ctx %>/admin_home.jsp">Back</a></p>
</body>
</html>
