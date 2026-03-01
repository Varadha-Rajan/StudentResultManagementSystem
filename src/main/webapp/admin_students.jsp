<%@page import="java.util.List"%>
<%@page import="dao.StudentDAO"%>
<%@page import="model.Student"%>
<%
    StudentDAO dao = new StudentDAO();
    List<Student> students = dao.findAll();
    String ctx = request.getContextPath();
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Admin  Manage Students</title>
  <style>
  /* Admin Manage Students Styles */
body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    padding: 20px;
    background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
    margin: 0;
    min-height: 100vh;
}

h1 {
    font-size: 32px;
    margin-bottom: 15px;
    color: #2c3e50;
    text-align: center;
    font-weight: 600;
}

.nav {
    margin-bottom: 20px;
    text-align: center;
    padding: 15px;
    background: white;
    border-radius: 8px;
    box-shadow: 0 2px 10px rgba(0,0,0,0.1);
}

.nav a {
    color: #3498db;
    text-decoration: none;
    font-weight: 500;
    margin: 0 10px;
    padding: 8px 16px;
    border-radius: 5px;
    transition: all 0.3s ease;
}

.nav a:hover {
    background: #3498db;
    color: white;
}

h3 {
    color: #2c3e50;
    margin: 25px 0 15px 0;
    font-size: 22px;
    border-left: 4px solid #3498db;
    padding-left: 12px;
}

.table-wrap {
    max-height: 420px;
    overflow-y: auto;
    border: 1px solid #ddd;
    background: #fff;
    padding: 0;
    border-radius: 8px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.1);
}

table {
    border-collapse: collapse;
    width: 100%;
    min-width: 720px;
}

th, td {
    border: 1px solid #e0e0e0;
    padding: 12px 15px;
    text-align: left;
}

thead th {
    background: linear-gradient(135deg, #3498db, #2980b9);
    color: white;
    position: sticky;
    top: 0;
    z-index: 2;
    font-weight: 600;
    text-transform: uppercase;
    font-size: 14px;
    letter-spacing: 0.5px;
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

.actions form {
    display: inline;
    margin: 0;
    padding: 0;
}

.btn {
    padding: 8px 16px;
    margin-right: 8px;
    cursor: pointer;
    border: none;
    border-radius: 4px;
    font-weight: 500;
    transition: all 0.3s ease;
}

.btn-delete {
    background: #e74c3c;
    color: white;
}

.btn-delete:hover {
    background: #c0392b;
    transform: translateY(-1px);
    box-shadow: 0 2px 5px rgba(0,0,0,0.2);
}

.btn-report {
    color: #3498db;
    text-decoration: none;
    margin-left: 8px;
    padding: 8px 16px;
    border: 1px solid #3498db;
    border-radius: 4px;
    transition: all 0.3s ease;
    display: inline-block;
}

.btn-report:hover {
    background: #3498db;
    color: white;
    text-decoration: none;
    transform: translateY(-1px);
    box-shadow: 0 2px 5px rgba(0,0,0,0.2);
}

.add-form {
    margin-top: 30px;
    border: 1px solid #ddd;
    padding: 20px;
    width: 400px;
    background: white;
    border-radius: 8px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.1);
}

.add-form h3 {
    margin-top: 0;
    color: #27ae60;
    border-left: 4px solid #27ae60;
}

.add-form label {
    display: block;
    margin-bottom: 5px;
    font-weight: 500;
    color: #2c3e50;
}

.add-form input[type="text"],
.add-form input[type="date"] {
    width: 100%;
    padding: 10px;
    border: 1px solid #ddd;
    border-radius: 4px;
    font-size: 14px;
    transition: border-color 0.3s ease;
    box-sizing: border-box;
}

.add-form input[type="text"]:focus,
.add-form input[type="date"]:focus {
    border-color: #3498db;
    outline: none;
    box-shadow: 0 0 0 2px rgba(52, 152, 219, 0.2);
}

.add-form button[type="submit"] {
    background: #27ae60;
    color: white;
    padding: 12px 25px;
    border: none;
    border-radius: 4px;
    cursor: pointer;
    font-weight: 600;
    font-size: 16px;
    transition: all 0.3s ease;
    width: 100%;
    margin-top: 10px;
}

.add-form button[type="submit"]:hover {
    background: #219a52;
    transform: translateY(-2px);
    box-shadow: 0 4px 8px rgba(0,0,0,0.2);
}

/* Responsive design */
@media (max-width: 768px) {
    body {
        padding: 10px;
    }
    
    .nav {
        padding: 10px;
    }
    
    .nav a {
        display: block;
        margin: 5px 0;
    }
    
    .add-form {
        width: 100%;
        max-width: 400px;
    }
    
    .table-wrap {
        max-height: 350px;
    }
}
   
  </style>
</head>
<body>
  <h1>Admin  Manage Students</h1>

  <div class="nav">
    <a href="<%= ctx %>/admin_home.jsp">Home</a> |
    <a href="<%= ctx %>/admin_marks.jsp">Marks</a> |
    <a href="<%= ctx %>/admin_report.jsp">Reports</a> |
    <a href="<%= ctx %>/logout">Logout</a>
  </div>

  <h3>Student List</h3>

  <div class="table-wrap">
    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Roll No</th>
          <th>Name</th>
          <th>DOB</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        <% if (students != null && !students.isEmpty()) {
             for (Student s : students) { %>
          <tr>
            <td><%= s.getId() %></td>
            <td><%= s.getRollNo() %></td>
            <td><%= s.getName() %></td>
            <td><%= s.getDob() == null ? "-" : s.getDob() %></td>
            <td class="actions">
              <form method="post" action="<%= ctx %>/admin/students"
                    onsubmit="return confirm('Delete student <%= s.getName() %>?');">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= s.getId() %>">
                <button type="submit" class="btn btn-delete">Delete</button>
              </form>

              <a class="btn-report" href="<%= ctx %>/grades/student?id=<%= s.getId() %>">Report</a>
            </td>
          </tr>
        <% } } else { %>
          <tr><td colspan="5">No students found.</td></tr>
        <% } %>
      </tbody>
    </table>
  </div>

  <!-- Add student form -->
  <div class="add-form">
    <h3>Add New Student</h3>
    <form method="post" action="<%= ctx %>/admin/students">
      <input type="hidden" name="action" value="add">

      <label>Roll No:</label><br>
      <input type="text" name="roll_no" required><br><br>

      <label>Name:</label><br>
      <input type="text" name="name" required><br><br>

      <label>Date of Birth:</label><br>
      <input type="date" name="dob"><br><br>

      <button type="submit" class="btn">Add Student</button>
    </form>
  </div>

</body>
</html>
