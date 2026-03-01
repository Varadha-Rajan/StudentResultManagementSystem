package servlet;

import dao.UserDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * LoginServlet
 * - POST /login with parameters username and password
 * - On success: puts User object (with studentId) into session and redirects:
 *      - ADMIN -> /admin_home.jsp
 *      - STUDENT -> /student_home.jsp
 * - On failure: forwards back to login.jsp with error message
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // show login page if GET
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (username == null || password == null || username.isBlank() || password.isBlank()) {
            req.setAttribute("error", "Please enter username and password.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }

        // Authenticate (UserDAO.authenticate uses findByUsername and compares password)
        User user = userDAO.authenticate(username.trim(), password.trim());
        if (user == null) {
            // authentication failed
            req.setAttribute("error", "Invalid username or password.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }

        // At this point, user is authenticated.
        // To ensure we have the latest fields (including studentId), reload from DB:
        User fresh = userDAO.findByUsername(user.getUsername());
        if (fresh == null) {
            // unexpected
            req.setAttribute("error", "Cannot load user details.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }

        // Store full user in session
        HttpSession session = req.getSession(true);
        session.setAttribute("user", fresh);

        // Redirect based on role
        String role = fresh.getRole();
        String ctx = req.getContextPath();
        if (role != null && role.equalsIgnoreCase("ADMIN")) {
            resp.sendRedirect(ctx + "/admin_home.jsp");
        } else {
            // default student landing
            resp.sendRedirect(ctx + "/student_home.jsp");
        }
    }
}
