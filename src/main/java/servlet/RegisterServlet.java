package servlet;

import dao.UserDAO;
import model.User;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String fullName = req.getParameter("full_name");

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole("STUDENT");
        user.setFullName(fullName);

        UserDAO dao = new UserDAO();
        boolean success = dao.registerUser(user);

        if (success) {
            req.setAttribute("msg", "Registration successful! Please log in.");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        } else {
            req.setAttribute("error", "Username already exists or registration failed.");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }
    }
}
