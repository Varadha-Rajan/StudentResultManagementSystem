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
<head><meta charset="utf-8"><title>Student Home</title>
<style>
/* Student Home Page Styles */
body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    padding: 40px;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    margin: 0;
    min-height: 100vh;
    color: #333;
    line-height: 1.6;
}

h1 {
    font-size: 36px;
    margin-bottom: 30px;
    color: white;
    text-align: center;
    font-weight: 600;
    text-shadow: 1px 1px 3px rgba(0,0,0,0.3);
    padding: 20px;
    background: rgba(255, 255, 255, 0.1);
    border-radius: 10px;
    backdrop-filter: blur(10px);
}

p {
    background: rgba(255, 255, 255, 0.95);
    padding: 20px 25px;
    border-radius: 8px;
    margin-bottom: 20px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.1);
    transition: transform 0.3s ease;
}

p:hover {
    transform: translateY(-2px);
    box-shadow: 0 6px 20px rgba(0,0,0,0.15);
}

p:first-of-type {
    text-align: center;
}

p:nth-of-type(2) {
    text-align: center;
}

p:last-of-type {
    text-align: center;
    margin-top: 30px;
}

a {
    color: #3498db;
    text-decoration: none;
    font-weight: 500;
    transition: all 0.3s ease;
    padding: 8px 16px;
    border-radius: 5px;
}

a:hover {
    background: #3498db;
    color: white;
    text-decoration: none;
}

/* Style for the "View My Full Report" link */
p:first-of-type a {
    background: #27ae60;
    color: white;
    padding: 12px 24px;
    font-size: 16px;
    font-weight: 600;
    border-radius: 6px;
    display: inline-block;
}

p:first-of-type a:hover {
    background: #219a52;
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(0,0,0,0.2);
}

/* Style for semester links */
p:nth-of-type(2) strong {
    color: #2c3e50;
    font-size: 16px;
    margin-right: 15px;
}

p:nth-of-type(2) a {
    margin: 0 8px;
    padding: 6px 12px;
    border: 1px solid #3498db;
}

p:nth-of-type(2) a:hover {
    background: #3498db;
    color: white;
}

/* Style for logout link */
p:last-of-type a {
    background: #e74c3c;
    color: white;
    padding: 10px 20px;
    font-weight: 600;
    border-radius: 6px;
}

p:last-of-type a:hover {
    background: #c0392b;
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(0,0,0,0.2);
}

/* Responsive design */
@media (max-width: 768px) {
    body {
        padding: 25px 20px;
    }
    
    h1 {
        font-size: 28px;
        padding: 15px;
    }
    
    p {
        padding: 15px 20px;
    }
    
    p:nth-of-type(2) strong {
        display: block;
        margin-bottom: 10px;
        text-align: center;
    }
    
    p:nth-of-type(2) a {
        display: inline-block;
        margin: 5px;
    }
}

@media (max-width: 480px) {
    body {
        padding: 20px 15px;
    }
    
    h1 {
        font-size: 24px;
    }
    
    p:first-of-type a {
        padding: 10px 20px;
        font-size: 15px;
    }
    
    p:nth-of-type(2) a {
        display: block;
        margin: 8px 0;
        text-align: center;
    }
}
</style>
</head>
<body>
  <h1>Welcome, <%= u.getFullName() %> (Student)</h1>

  <p><a href="<%= ctx %>/myreport">View My Full Report</a></p>

  <p>
    <strong>Quick semester reports:</strong>
    <a href="<%= ctx %>/myreport?semester=1">Sem 1</a> |
    <a href="<%= ctx %>/myreport?semester=2">Sem 2</a> |
    <a href="<%= ctx %>/myreport?semester=3">Sem 3</a>
  </p>

  <p><a href="<%= ctx %>/logout">Logout</a></p>
</body>
</html>
