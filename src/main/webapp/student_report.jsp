<%@page import="java.util.List,java.util.Map" %>
<%@page import="model.Student" %>
<%
    Student student = (Student) request.getAttribute("student");
    List<Map<String,Object>> marksWithGrades = (List<Map<String,Object>>) request.getAttribute("marksWithGrades");
    Double gpa = (Double) request.getAttribute("gpa");
    String scaleName = (String) request.getAttribute("scaleName");
    String ctx = request.getContextPath();
    String studentId = student != null ? String.valueOf(student.getId()) : "";
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Report Card - <%= student != null ? student.getName() : "" %></title>
  <style>
/* Report Card Styles */
body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    padding: 30px;
    background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
    margin: 0;
    min-height: 100vh;
    color: #333;
    line-height: 1.6;
}

.header {
    display: flex;
    justify-content: space-between;
    align-items: flex-start;
    background: white;
    padding: 25px 30px;
    border-radius: 10px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.1);
    margin-bottom: 25px;
    flex-wrap: wrap;
}

.header h1 {
    margin: 0 0 10px 0;
    color: #2c3e50;
    font-size: 28px;
    font-weight: 600;
}

.header p {
    margin: 5px 0;
    color: #555;
    font-size: 15px;
}

.header strong {
    color: #2c3e50;
}

.no-print {
    display: flex;
    gap: 15px;
    align-items: center;
    flex-wrap: wrap;
}

.print-btn {
    padding: 10px 20px;
    background: #3498db;
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    font-weight: 500;
    transition: all 0.3s ease;
    font-size: 14px;
}

.print-btn:hover {
    background: #2980b9;
    transform: translateY(-2px);
    box-shadow: 0 4px 8px rgba(0,0,0,0.2);
}

.no-print a {
    color: #27ae60;
    text-decoration: none;
    padding: 8px 16px;
    border: 1px solid #27ae60;
    border-radius: 5px;
    transition: all 0.3s ease;
    font-weight: 500;
}

.no-print a:hover {
    background: #27ae60;
    color: white;
    text-decoration: none;
}

table {
    border-collapse: collapse;
    width: 100%;
    margin-top: 20px;
    background: white;
    border-radius: 8px;
    overflow: hidden;
    box-shadow: 0 4px 15px rgba(0,0,0,0.1);
}

th, td {
    border: 1px solid #e0e0e0;
    padding: 12px 15px;
    text-align: center;
}

th {
    background: linear-gradient(135deg, #2c3e50, #34495e);
    color: white;
    font-weight: 600;
    text-transform: uppercase;
    font-size: 13px;
    letter-spacing: 0.5px;
    border-color: #2c3e50;
}

tbody tr {
    transition: background-color 0.2s ease;
}

tbody tr:nth-child(even) {
    background-color: #f8f9fa;
}

tbody tr:hover {
    background-color: #e3f2fd;
}

/* Style specific columns */
td:nth-child(5) { /* Percent column */
    color: #e74c3c;
    font-weight: 600;
}

td:nth-child(6) { /* Grade column */
    color: #27ae60;
    font-weight: 600;
    font-size: 15px;
}

td:nth-child(7) { /* Point column */
    color: #3498db;
    font-weight: 600;
}

h3 {
    margin-top: 25px;
    padding: 15px 20px;
    background: white;
    border-radius: 8px;
    color: #2c3e50;
    font-size: 22px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.1);
    text-align: center;
    border-left: 4px solid #27ae60;
}

p.no-print:last-of-type {
    text-align: center;
    margin-top: 25px;
    padding: 15px;
    background: white;
    border-radius: 8px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.1);
}

p.no-print:last-of-type a {
    color: #7f8c8d;
    text-decoration: none;
    padding: 8px 16px;
    border: 1px solid #7f8c8d;
    border-radius: 5px;
    transition: all 0.3s ease;
    font-weight: 500;
}

p.no-print:last-of-type a:hover {
    background: #7f8c8d;
    color: white;
}

/* Print styles - enhanced */
@media print {
    .no-print { display: none !important; }
    body { 
        margin: 0; 
        padding: 15px;
        background: white !important;
        color: black !important;
    }
    
    .header {
        box-shadow: none;
        border: 1px solid #ddd;
        margin-bottom: 15px;
    }
    
    table {
        box-shadow: none;
        border: 1px solid #ddd;
    }
    
    th {
        background: #f0f0f0 !important;
        color: black !important;
        border-color: #ddd !important;
    }
    
    h3 {
        box-shadow: none;
        border: 1px solid #ddd;
        background: white !important;
        color: black !important;
    }
}

/* Responsive design */
@media (max-width: 768px) {
    body {
        padding: 20px 15px;
    }
    
    .header {
        flex-direction: column;
        gap: 15px;
        padding: 20px;
    }
    
    .no-print {
        justify-content: center;
        width: 100%;
    }
    
    table {
        font-size: 14px;
    }
    
    th, td {
        padding: 10px 8px;
    }
}

@media (max-width: 480px) {
    body {
        padding: 15px 10px;
    }
    
    .header h1 {
        font-size: 24px;
    }
    
    table {
        display: block;
        overflow-x: auto;
    }
    
    .no-print {
        flex-direction: column;
        align-items: stretch;
    }
    
    .print-btn, .no-print a {
        text-align: center;
        margin: 5px 0;
    }
}
  </style>
</head>
<body>
  <div class="header">
    <div>
      <h1>Report Card - <%= student != null ? student.getName() : "" %></h1>
      <p>Roll No: <strong><%= student != null ? student.getRollNo() : "" %></strong></p>
      <p>Scale: <%= scaleName %></p>
    </div>
    <div class="no-print">
      <button class="print-btn" onclick="window.print()">Print / Save as PDF</button>
      &nbsp;
      <a href="<%= ctx %>/reports/student.csv?id=<%= studentId %>">Download CSV</a>
    </div>
  </div>

  <table>
    <thead>
      <tr>
        <th>Subject</th>
        <th>Semester</th>
        <th>Marks</th>
        <th>Max</th>
        <th>Percent</th>
        <th>Grade</th>
        <th>Point</th>
      </tr>
    </thead>
    <tbody>
      <% if (marksWithGrades != null && !marksWithGrades.isEmpty()) {
           for (Map<String,Object> row : marksWithGrades) {
               model.Mark mark = (model.Mark) row.get("mark");
               Double percent = (Double) row.get("percent");
               String grade = (String) row.get("grade");
               Double point = (Double) row.get("point");
      %>
        <tr>
          <td><%= mark.getSubject() %></td>
          <td><%= mark.getSemester() %></td>
          <td><%= mark.getMarks() %></td>
          <td><%= mark.getMaxMarks() %></td>
          <td><%= percent != null ? String.format("%.2f %%", percent * 100) : "-" %></td>
          <td><%= grade %></td>
          <td><%= point != null ? String.format("%.2f", point) : "-" %></td>
        </tr>
      <%   }
         } else { %>
        <tr><td colspan="7">No marks available</td></tr>
      <% } %>
    </tbody>
  </table>

  <h3>GPA: <%= gpa == null ? "0.00" : String.format("%.2f", gpa) %></h3>

  <p class="no-print"><a href="<%= ctx %>/student_home.jsp">Back</a></p>
</body>
</html>
