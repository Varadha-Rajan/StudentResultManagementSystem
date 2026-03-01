<%@page import="model.User" %>
<%
    User u = (User) session.getAttribute("user");
    if (u == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String ctx = request.getContextPath();
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Admin Home</title>
  <link rel="stylesheet" href="<%= ctx %>/cs/royal.css">
  <style>
  /* royal.css - Admin Home Page Styles */

.royal-body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    margin: 0;
    padding: 0;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    min-height: 100vh;
    color: #333;
}

.royal-header {
    background: rgba(255, 255, 255, 0.95);
    padding: 20px 40px;
    box-shadow: 0 2px 15px rgba(0, 0, 0, 0.1);
    display: flex;
    justify-content: space-between;
    align-items: center;
    flex-wrap: wrap;
}

.royal-header h1 {
    margin: 0;
    color: #2c3e50;
    font-size: 28px;
    font-weight: 600;
}

.royal-header div {
    display: flex;
    gap: 15px;
    flex-wrap: wrap;
}

.royal-logout {
    background: #3498db;
    color: white;
    padding: 10px 20px;
    text-decoration: none;
    border-radius: 5px;
    font-weight: 500;
    transition: all 0.3s ease;
    border: none;
    cursor: pointer;
    display: inline-block;
}

.royal-logout:hover {
    background: #2980b9;
    transform: translateY(-2px);
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
}

/* Dashboard content styles */
.royal-body > div:last-child {
    background: rgba(255, 255, 255, 0.95);
    border-radius: 10px;
    box-shadow: 0 5px 20px rgba(0, 0, 0, 0.1);
    margin: 30px auto;
    padding: 25px;
    max-width: 1000px;
    width: 90%;
}

.royal-body h3 {
    color: #2c3e50;
    margin-top: 0;
    font-size: 24px;
    border-bottom: 2px solid #3498db;
    padding-bottom: 10px;
}

.royal-body p {
    color: #555;
    line-height: 1.6;
    font-size: 16px;
    margin: 15px 0 0 0;
}

/* Responsive design */
@media (max-width: 768px) {
    .royal-header {
        flex-direction: column;
        gap: 15px;
        text-align: center;
        padding: 20px;
    }
    
    .royal-header div {
        justify-content: center;
    }
    
    .royal-header h1 {
        font-size: 24px;
    }
    
    .royal-logout {
        padding: 8px 16px;
        font-size: 14px;
    }
}
  </style>
</head>
<body class="royal-body">
  <div class="royal-header">
    <h1>Welcome, <%= u.getFullName() %> (Admin)</h1>
    <div>
      <a class="royal-logout" href="<%= ctx %>/admin_students.jsp">Manage Students</a>
      <a class="royal-logout" href="<%= ctx %>/admin_marks.jsp">Manage Marks</a>
      <a class="royal-logout" href="<%= ctx %>/admin_report.jsp">Reports</a>
      <a class="royal-logout" href="<%= ctx %>/logout">Logout</a>
    </div>
  </div>

  <div style="width:90%;max-width:1000px;margin:24px auto;background:rgba(255,255,255,0.02);padding:18px;border-radius:10px;">
    <h3>Admin Dashboard</h3>
    <p>Authentication module ready. Use the links above to open the Admin modules separately.</p>
  </div>
</body>
</html>
