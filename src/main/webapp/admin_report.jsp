<%@ page import="java.util.List" %>
<%@ page import="servlet.AdminReportServlet.SubjectAverage" %>
<%
    List<SubjectAverage> averages = (List<SubjectAverage>) request.getAttribute("averages");
    String scaleName = (String) request.getAttribute("scaleName");
    String ctx = request.getContextPath();
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Admin  Grade Summary</title>
  <style>
    /* Admin Grade Summary Styles */
body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    padding: 30px;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    margin: 0;
    min-height: 100vh;
    color: #333;
}

h1 {
    font-size: 32px;
    margin-bottom: 20px;
    color: white;
    text-align: center;
    font-weight: 600;
    text-shadow: 1px 1px 3px rgba(0,0,0,0.3);
}

p:first-of-type {
    background: rgba(255, 255, 255, 0.9);
    padding: 15px 20px;
    border-radius: 8px;
    margin-bottom: 25px;
    font-size: 16px;
    box-shadow: 0 2px 10px rgba(0,0,0,0.1);
}

p:first-of-type strong {
    color: #e74c3c;
    font-size: 18px;
}

p:nth-of-type(2) {
    background: rgba(255, 255, 255, 0.95);
    padding: 15px 20px;
    border-radius: 8px;
    margin-bottom: 25px;
    text-align: center;
    box-shadow: 0 2px 10px rgba(0,0,0,0.1);
}

p:nth-of-type(2) a {
    color: #3498db;
    text-decoration: none;
    font-weight: 500;
    margin: 0 15px;
    padding: 8px 16px;
    border-radius: 5px;
    transition: all 0.3s ease;
}

p:nth-of-type(2) a:hover {
    background: #3498db;
    color: white;
    text-decoration: none;
}

table {
    border-collapse: collapse;
    width: 100%;
    background: white;
    border-radius: 8px;
    overflow: hidden;
    box-shadow: 0 5px 20px rgba(0,0,0,0.2);
    margin-top: 20px;
}

thead {
    background: linear-gradient(135deg, #2c3e50, #34495e);
}

th {
    color: white;
    padding: 16px 20px;
    text-align: center;
    font-weight: 600;
    text-transform: uppercase;
    font-size: 14px;
    letter-spacing: 0.5px;
    border: none;
}

td {
    padding: 14px 20px;
    border-bottom: 1px solid #e0e0e0;
    text-align: center;
    font-size: 15px;
}

tbody tr {
    transition: background-color 0.2s ease;
}

tbody tr:nth-child(even) {
    background-color: #f8f9fa;
}

tbody tr:hover {
    background-color: #e3f2fd;
    transform: translateY(-1px);
    box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

tbody tr:last-child td {
    border-bottom: none;
}

/* Style for GPA values to make them stand out */
td:nth-child(3) {
    font-weight: 600;
    color: #27ae60;
    font-size: 16px;
}

/* Style for the "No data available" row */
td[colspan="3"] {
    color: #7f8c8d;
    font-style: italic;
    padding: 30px;
    text-align: center;
}

/* Responsive design */
@media (max-width: 768px) {
    body {
        padding: 20px 15px;
    }
    
    h1 {
        font-size: 26px;
    }
    
    p:nth-of-type(2) a {
        display: block;
        margin: 8px 0;
    }
    
    table {
        font-size: 14px;
    }
    
    th, td {
        padding: 12px 8px;
    }
    
    th {
        font-size: 12px;
    }
}

@media (max-width: 480px) {
    body {
        padding: 15px 10px;
    }
    
    h1 {
        font-size: 22px;
    }
    
    table {
        display: block;
        overflow-x: auto;
    }
}
  </style>
</head>
<body>
  <h1>Admin  Grade Summary</h1>
  <p>Scale: <strong><%= scaleName == null ? "Default" : scaleName %></strong></p>

  <p>
    <a href="<%= ctx %>/reports/admin.csv">Download CSV</a> |
    <a href="<%= ctx %>/admin_home.jsp">Back</a>
  </p>

  <table>
    <thead>
      <tr><th>Subject</th><th>Semester</th><th>Avg GPA</th></tr>
    </thead>
    <tbody>
    <% if (averages != null && !averages.isEmpty()) {
         for (SubjectAverage a : averages) { %>
          <tr>
            <td><%= a.getSubject() %></td>
            <td><%= a.getSemester() %></td>
            <td><%= String.format("%.2f", a.getAvgGPA()) %></td>
          </tr>
    <%   }
       } else { %>
        <tr><td colspan="3">No data available</td></tr>
    <% } %>
    </tbody>
  </table>
</body>
</html>
