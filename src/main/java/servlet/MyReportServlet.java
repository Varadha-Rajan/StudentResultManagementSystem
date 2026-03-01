package servlet;

import dao.StudentDAO;
import model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/myreport")
public class MyReportServlet extends HttpServlet {
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String context = req.getContextPath();

        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(context + "/login.jsp");
            return;
        }

        Object userObj = session.getAttribute("user");
        String username = null;
        String fullName = null;
        Integer userId = null;

        try {
            try { Object un = userObj.getClass().getMethod("getUsername").invoke(userObj); if (un != null) username = String.valueOf(un); } catch (NoSuchMethodException ignore) {}
            try { Object fn = userObj.getClass().getMethod("getFullName").invoke(userObj); if (fn != null) fullName = String.valueOf(fn); } catch (NoSuchMethodException ignore) {}
            try { Object idv = userObj.getClass().getMethod("getId").invoke(userObj); if (idv != null) userId = Integer.parseInt(String.valueOf(idv)); } catch (NoSuchMethodException ignore) {}
        } catch (Exception ignored) {}

        if ((username == null || username.isBlank())) {
            try { Object un = userObj.getClass().getMethod("getName").invoke(userObj); if (un != null) username = String.valueOf(un); } catch (Exception ignore) {}
        }
        if ((fullName == null || fullName.isBlank())) {
            try { Object fn = userObj.getClass().getMethod("getName").invoke(userObj); if (fn != null) fullName = String.valueOf(fn); } catch (Exception ignore) {}
        }

        Student student = null;
        if (username != null && !username.isBlank()) student = studentDAO.findByRollNo(username);
        if (student == null && fullName != null && !fullName.isBlank()) student = studentDAO.findByName(fullName);
        if (student == null && userId != null) student = studentDAO.findById(userId);

        if (student == null) {
            Student s = new Student();
            String roll = (username != null && !username.isBlank()) ? username : ("user" + (userId != null ? userId : System.currentTimeMillis()));
            String name = (fullName != null && !fullName.isBlank()) ? fullName : roll;
            s.setRollNo(roll);
            s.setName(name);
            s.setDob(null);

            boolean ok = studentDAO.insert(s);
            if (ok) student = studentDAO.findByRollNo(roll); else student = studentDAO.findByName(name);
        }

        if (student == null) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to create or resolve student row for user.");
            return;
        }

        String semester = req.getParameter("semester");
        StringBuilder target = new StringBuilder();
        target.append(context).append("/grades/student?id=").append(student.getId());
        if (semester != null && !semester.isBlank()) target.append("&semester=").append(semester);

        resp.sendRedirect(target.toString());
    }
}
