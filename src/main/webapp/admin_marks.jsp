<%@page import="java.util.List"%>
<%@page import="dao.MarkDAO"%>
<%@page import="dao.StudentDAO"%>
<%@page import="model.Mark"%>
<%@page import="model.Student"%>
<%
    StudentDAO studentDAO = new StudentDAO();
    MarkDAO markDAO = new MarkDAO();
    List<Student> students = studentDAO.findAll();
    List<Mark> marks = markDAO.findAll();
    String ctx = request.getContextPath();
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Manage Marks</title>
  <style>
  /* Manage Marks Page Styles */
body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    padding: 25px;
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

div:first-of-type {
    background: rgba(255, 255, 255, 0.95);
    padding: 15px;
    border-radius: 8px;
    margin-bottom: 25px;
    text-align: center;
    box-shadow: 0 4px 15px rgba(0,0,0,0.1);
}

div:first-of-type a {
    color: #3498db;
    text-decoration: none;
    font-weight: 500;
    margin: 0 15px;
    padding: 8px 16px;
    border-radius: 5px;
    transition: all 0.3s ease;
}

div:first-of-type a:hover {
    background: #3498db;
    color: white;
}

h3 {
    color: white;
    margin: 30px 0 20px 0;
    font-size: 24px;
    text-shadow: 1px 1px 2px rgba(0,0,0,0.3);
}

h4 {
    color: white;
    margin: 30px 0 15px 0;
    font-size: 20px;
    text-shadow: 1px 1px 2px rgba(0,0,0,0.3);
}

table {
    border-collapse: collapse;
    width: 100%;
    background: white;
    border-radius: 8px;
    overflow: hidden;
    box-shadow: 0 5px 20px rgba(0,0,0,0.2);
    margin-bottom: 30px;
}

thead {
    background: linear-gradient(135deg, #2c3e50, #34495e);
}

th {
    color: white;
    padding: 15px 12px;
    text-align: left;
    font-weight: 600;
    text-transform: uppercase;
    font-size: 14px;
    letter-spacing: 0.5px;
}

td {
    padding: 12px 15px;
    border-bottom: 1px solid #e0e0e0;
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

tbody tr:last-child td {
    border-bottom: none;
}

form[style*="display:inline"] {
    display: inline;
    margin: 0;
    padding: 0;
}

button[type="submit"] {
    background: #e74c3c;
    color: white;
    border: none;
    padding: 8px 16px;
    border-radius: 4px;
    cursor: pointer;
    font-weight: 500;
    transition: all 0.3s ease;
    margin-right: 8px;
}

button[type="submit"]:hover {
    background: #c0392b;
    transform: translateY(-1px);
    box-shadow: 0 2px 5px rgba(0,0,0,0.2);
}

a[href*="/grades/student"] {
    color: #3498db;
    text-decoration: none;
    padding: 8px 16px;
    border: 1px solid #3498db;
    border-radius: 4px;
    transition: all 0.3s ease;
    display: inline-block;
}

a[href*="/grades/student"]:hover {
    background: #3498db;
    color: white;
    text-decoration: none;
    transform: translateY(-1px);
    box-shadow: 0 2px 5px rgba(0,0,0,0.2);
}

/* Add Mark Form Styles */
form:last-of-type {
    background: white;
    padding: 25px;
    border-radius: 8px;
    box-shadow: 0 5px 20px rgba(0,0,0,0.2);
    max-width: 600px;
}

form:last-of-type > div {
    margin-bottom: 20px;
}

form:last-of-type label {
    display: inline-block;
    width: 120px;
    font-weight: 500;
    color: #2c3e50;
    margin-bottom: 5px;
}

form:last-of-type input[type="text"],
form:last-of-type input[type="number"],
form:last-of-type select {
    padding: 10px 12px;
    border: 1px solid #ddd;
    border-radius: 4px;
    font-size: 14px;
    width: 250px;
    transition: border-color 0.3s ease;
}

form:last-of-type input[type="text"]:focus,
form:last-of-type input[type="number"]:focus,
form:last-of-type select:focus {
    border-color: #3498db;
    outline: none;
    box-shadow: 0 0 0 2px rgba(52, 152, 219, 0.2);
}

form:last-of-type select {
    background: white;
    cursor: pointer;
}

form:last-of-type button[type="submit"] {
    background: #27ae60;
    color: white;
    padding: 12px 30px;
    border: none;
    border-radius: 4px;
    cursor: pointer;
    font-weight: 600;
    font-size: 16px;
    transition: all 0.3s ease;
    margin-top: 10px;
}

form:last-of-type button[type="submit"]:hover {
    background: #219a52;
    transform: translateY(-2px);
    box-shadow: 0 4px 8px rgba(0,0,0,0.2);
}

/* Responsive design */
@media (max-width: 768px) {
    body {
        padding: 15px;
    }
    
    div:first-of-type a {
        display: block;
        margin: 8px 0;
    }
    
    form:last-of-type {
        padding: 20px;
    }
    
    form:last-of-type label {
        display: block;
        width: 100%;
        margin-bottom: 8px;
    }
    
    form:last-of-type input[type="text"],
    form:last-of-type input[type="number"],
    form:last-of-type select {
        width: 100%;
        max-width: 300px;
    }
    
    table {
        font-size: 14px;
    }
    
    th, td {
        padding: 10px 8px;
    }
}
  </style>
</head>
<body>
  <h1>Admin  Marks</h1>
  <div><a href="<%= ctx %>/admin_students.jsp">Students</a> | <a href="<%= ctx %>/admin_report.jsp">Reports</a> | <a href="<%= ctx %>/logout">Logout</a></div>

  <h3>Marks</h3>
  <table border="1" cellpadding="6">
    <thead><tr><th>#</th><th>Student ID</th><th>Subject</th><th>Semester</th><th>Marks</th><th>Max</th><th>Credit</th><th>Actions</th></tr></thead>
    <tbody>
      <% if (marks != null) {
           for (Mark m : marks) { %>
        <tr>
          <td><%= m.getId() %></td>
          <td><%= m.getStudentId() %></td>
          <td><%= m.getSubject() %></td>
          <td><%= m.getSemester() %></td>
          <td><%= m.getMarks() %></td>
          <td><%= m.getMaxMarks() %></td>
          <td><%= m.getCredit() %></td>
          <td>
            <form style="display:inline" method="post" action="<%= ctx %>/admin/marks">
              <input type="hidden" name="action" value="delete">
              <input type="hidden" name="id" value="<%= m.getId()%>">
              <button type="submit">Delete</button>
            </form>
            <a href="<%= ctx %>/grades/student?id=<%= m.getStudentId() %>&semester=<%= m.getSemester() %>">View Grades</a>
          </td>
        </tr>
      <%   }
         } else { %>
        <tr><td colspan="8">No marks available</td></tr>
      <% } %>
    </tbody>
  </table>

  <h4>Add Mark</h4>
  <form method="post" action="<%= ctx %>/admin/marks">
    <input type="hidden" name="action" value="add">
    <div>
      <label>Student:</label>
      <select name="student_id" required>
        <% for (Student s : students) { %>
          <option value="<%= s.getId() %>"><%= s.getRollNo() %> - <%= s.getName() %></option>
        <% } %>
      </select>
    </div>
    <div><label>Subject:</label><input type="text" name="subject" required></div>
    <div><label>Semester:</label><input type="number" name="semester" min="1" required></div>
    <div><label>Marks:</label><input type="number" name="marks" min="0" required></div>
    <div><label>Max Marks:</label><input type="number" name="max_marks" value="100" min="1" required></div>
    <div><label>Credit:</label><input type="number" step="0.1" name="credit" value="1.0" min="0.1"></div>
    <div><button type="submit">Add Mark</button></div>
  </form>
</body>
</html>
