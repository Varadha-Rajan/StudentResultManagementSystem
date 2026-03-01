<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
</head>
<body>
    <h2>Register New Student</h2>

    <form action="register" method="post">
        <label>Full Name:</label><br>
        <input type="text" name="full_name" required><br><br>

        <label>Username (Roll No):</label><br>
        <input type="text" name="username" required><br><br>

        <label>Password:</label><br>
        <input type="password" name="password" required><br><br>

        <input type="submit" value="Register">
    </form>

    <p style="color:green;"><%= request.getAttribute("msg") == null ? "" : request.getAttribute("msg") %></p>
    <p style="color:red;"><%= request.getAttribute("error") == null ? "" : request.getAttribute("error") %></p>

    <p>Already have an account? <a href="login.jsp">Login here</a></p>
</body>
</html>
