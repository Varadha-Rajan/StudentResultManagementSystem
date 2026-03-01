package servlet;

import dao.MarkDAO;
import model.Mark;
import utils.GradeCalculator;
import model.GradeScale;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

/**
 * AdminReportServlet -> /admin/report
 * Computes avg GPA per subject+semester and forwards to JSP.
 */
@WebServlet("/admin/report")
public class AdminReportServlet extends HttpServlet {
    private final MarkDAO markDAO = new MarkDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // security: ensure logged-in admin
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        Object userObj = session.getAttribute("user");
        boolean isAdmin = false;
        try {
            Object role = userObj.getClass().getMethod("getRole").invoke(userObj);
            isAdmin = role != null && "ADMIN".equalsIgnoreCase(role.toString());
        } catch (Exception ignored) {}

        if (!isAdmin) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
            return;
        }

        // compute summary
        GradeScale scale = GradeCalculator.defaultScale();
        List<Mark> marks = markDAO.findAll();

        Map<String, List<Mark>> groups = new HashMap<>();
        for (Mark m : marks) {
            String key = m.getSubject() + "::" + m.getSemester();
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(m);
        }

        List<SubjectAverage> averages = new ArrayList<>();
        for (Map.Entry<String, List<Mark>> e : groups.entrySet()) {
            String[] parts = e.getKey().split("::", 2);
            String subject = parts.length > 0 ? parts[0] : "";
            int semester = parts.length > 1 ? Integer.parseInt(parts[1]) : 0;
            double avgGPA = GradeCalculator.calculateGPA(e.getValue(), scale);
            averages.add(new SubjectAverage(subject, semester, avgGPA));
        }

        // sort for nicer display
        averages.sort(Comparator.comparingInt(SubjectAverage::getSemester)
                .thenComparing(SubjectAverage::getSubject));

        // DEBUG (uncomment while testing):
        // System.out.println("AdminReportServlet: averages count = " + averages.size());

        req.setAttribute("averages", averages);
        req.setAttribute("scaleName", scale.getName());
        // forward to the JSP that will render the HTML view
        req.getRequestDispatcher("/admin_report.jsp").forward(req, resp);
    }

    // simple data holder available to JSP via import "servlet.AdminReportServlet.SubjectAverage"
    public static class SubjectAverage {
        private final String subject;
        private final int semester;
        private final double avgGPA;
        public SubjectAverage(String subject, int semester, double avgGPA) {
            this.subject = subject; this.semester = semester; this.avgGPA = avgGPA;
        }
        public String getSubject() { return subject; }
        public int getSemester() { return semester; }
        public double getAvgGPA() { return avgGPA; }
    }
}
