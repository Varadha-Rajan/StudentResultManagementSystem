package servlet;

import dao.MarkDAO;
import model.Mark;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/marks")
public class AdminMarkServlet extends HttpServlet {
    private final MarkDAO markDAO = new MarkDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("add".equals(action)) {
                int studentId = Integer.parseInt(req.getParameter("student_id"));
                String subject = req.getParameter("subject");
                int semester = Integer.parseInt(req.getParameter("semester"));
                int marks = Integer.parseInt(req.getParameter("marks"));
                int maxMarks = Integer.parseInt(req.getParameter("max_marks"));
                double credit = 1.0;
                try { credit = Double.parseDouble(req.getParameter("credit")); } catch (Exception ignore) {}

                Mark m = new Mark();
                m.setStudentId(studentId);
                m.setSubject(subject);
                m.setSemester(semester);
                m.setMarks(marks);
                m.setMaxMarks(maxMarks);
                m.setCredit(credit);

                markDAO.insert(m);

            } else if ("delete".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                markDAO.delete(id);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        resp.sendRedirect(req.getContextPath() + "/admin_marks.jsp");
    }
}
