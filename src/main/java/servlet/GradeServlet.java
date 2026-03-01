package servlet;

import dao.MarkDAO;
import dao.StudentDAO;
import model.Mark;
import model.Student;
import model.GradeScale;
import utils.GradeCalculator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/grades/*")
public class GradeServlet extends HttpServlet {
    private final MarkDAO markDAO = new MarkDAO();
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        GradeScale scale = GradeCalculator.defaultScale();
        String path = req.getPathInfo();
        String action = (path != null) ? path.replace("/", "") : "";

        try {
            if ("student".equalsIgnoreCase(action)) {
                handleStudentReport(req, resp, scale);
                return;
            }
            if ("admin".equalsIgnoreCase(action) || action.isEmpty()) {
                handleAdminSummary(req, resp, scale);
                return;
            }
            resp.sendRedirect(req.getContextPath() + "/grades/admin");
        } catch (Exception ex) {
            ex.printStackTrace();
            resp.sendError(500, "Server error: " + ex.getMessage());
        }
    }

    private boolean isAdmin(HttpServletRequest req) {
        HttpSession s = req.getSession(false);
        if (s == null) return false;
        Object u = s.getAttribute("user");
        if (u == null) return false;
        try {
            Object role = u.getClass().getMethod("getRole").invoke(u);
            return role != null && "ADMIN".equalsIgnoreCase(String.valueOf(role));
        } catch (Exception e) {
            return false;
        }
    }

    private Integer sessionUserId(HttpServletRequest req) {
        HttpSession s = req.getSession(false);
        if (s == null) return null;
        Object u = s.getAttribute("user");
        if (u == null) return null;
        try {
            Object idv = u.getClass().getMethod("getId").invoke(u);
            if (idv != null) return Integer.parseInt(String.valueOf(idv));
        } catch (Exception e) { }
        return null;
    }

    private String sessionUsername(HttpServletRequest req) {
        HttpSession s = req.getSession(false);
        if (s == null) return null;
        Object u = s.getAttribute("user");
        if (u == null) return null;
        try {
            Object un = u.getClass().getMethod("getUsername").invoke(u);
            if (un != null) return String.valueOf(un);
        } catch (Exception e) { }
        return null;
    }

    private void handleStudentReport(HttpServletRequest req, HttpServletResponse resp, GradeScale scale)
            throws ServletException, IOException {
        String sid = req.getParameter("id");
        String username = req.getParameter("username");
        String nameParam = req.getParameter("name");
        String semParam = req.getParameter("semester");

        Student student = null;

        if (sid != null && !sid.trim().isEmpty()) {
            try {
                int studentId = Integer.parseInt(sid);
                student = studentDAO.findById(studentId);
            } catch (NumberFormatException ignore) {}
        }

        if (student == null && username != null && !username.trim().isEmpty()) {
            student = studentDAO.findByRollNo(username);
        }

        if (student == null && nameParam != null && !nameParam.trim().isEmpty()) {
            student = studentDAO.findByName(nameParam);
        }

        if (student == null) {
            Integer sessId = sessionUserId(req);
            if (sessId != null) student = studentDAO.findById(sessId);
        }

        if (student == null) {
            resp.sendError(404, "Student not found");
            return;
        }

        if (!isAdmin(req)) {
            Integer sessId = sessionUserId(req);
            if (sessId != null && sessId.intValue() == student.getId()) {
                // allowed
            } else {
                boolean allowedByRoll = false;
                String sessUsername = sessionUsername(req);
                if (sessUsername != null && !sessUsername.isBlank()) {
                    if (sessUsername.equalsIgnoreCase(student.getRollNo())) allowedByRoll = true;
                }
                if (!allowedByRoll) {
                    resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
                    return;
                }
            }
        }

        int semester = -1;
        if (semParam != null && !semParam.trim().isEmpty()) {
            try { semester = Integer.parseInt(semParam); } catch (NumberFormatException ignore) { semester = -1; }
        }

        List<Mark> all = markDAO.findByStudent(student.getId());
        List<Mark> marks = new ArrayList<>();
        if (semester > 0) {
            for (Mark mm : all) if (mm.getSemester() == semester) marks.add(mm);
        } else {
            marks = all;
        }

        List<Map<String, Object>> gradeRows = new ArrayList<>();
        for (Mark m : marks) {
            Map<String, Object> gr = GradeCalculator.gradeForMark(m, scale);
            gr.put("mark", m);
            gradeRows.add(gr);
        }

        double gpa = GradeCalculator.calculateGPA(marks, scale);

        req.setAttribute("student", student);
        req.setAttribute("marksWithGrades", gradeRows);
        req.setAttribute("gpa", gpa);
        req.setAttribute("scaleName", scale.getName());
        req.getRequestDispatcher("/student_report.jsp").forward(req, resp);
    }

    private void handleAdminSummary(HttpServletRequest req, HttpServletResponse resp, GradeScale scale)
            throws ServletException, IOException {
        List<Mark> all = markDAO.findAll();
        Map<String, List<Mark>> groups = new HashMap<>();
        for (Mark m : all) {
            String key = m.getSubject() + "::" + m.getSemester();
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(m);
        }

        List<Map<String, Object>> summary = new ArrayList<>();
        for (Map.Entry<String, List<Mark>> e : groups.entrySet()) {
            String[] parts = e.getKey().split("::", 2);
            String subject = parts.length > 0 ? parts[0] : "";
            int semester = parts.length > 1 ? Integer.parseInt(parts[1]) : 0;
            double avgGPA = GradeCalculator.calculateGPA(e.getValue(), scale);
            Map<String, Object> row = new HashMap<>();
            row.put("subject", subject);
            row.put("semester", semester);
            row.put("avgGPA", avgGPA);
            summary.add(row);
        }

        req.setAttribute("summary", summary);
        req.setAttribute("scaleName", scale.getName());
        req.getRequestDispatcher("/admin_grade_report.jsp").forward(req, resp);
    }
}
