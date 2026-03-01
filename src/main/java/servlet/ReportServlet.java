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
import java.io.PrintWriter;
import java.util.*;

/**
 * ReportServlet
 * - /reports/student?id=<id>&semester=<n>    -> forwards to student_report.jsp (printable)
 * - /reports/student.csv?id=<id>            -> returns CSV of all marks for the student
 * - /reports/admin                          -> forwards to admin_grade_report.jsp
 * - /reports/admin.csv                      -> returns CSV summary (subject,semester,avgGPA)
 */
@WebServlet("/reports/*")
public class ReportServlet extends HttpServlet {
    private final MarkDAO markDAO = new MarkDAO();
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo(); // like "/student" or "/student.csv" or "/admin"
        if (path == null) path = "";

        try {
            if (path.equalsIgnoreCase("/student") || path.equalsIgnoreCase("/student/")) {
                handleStudentHtml(req, resp);
                return;
            }
            if (path.equalsIgnoreCase("/student.csv") || path.equalsIgnoreCase("/student.csv/")) {
                handleStudentCsv(req, resp);
                return;
            }
            if (path.equalsIgnoreCase("/admin") || path.equalsIgnoreCase("/admin/")) {
                handleAdminHtml(req, resp);
                return;
            }
            if (path.equalsIgnoreCase("/admin.csv") || path.equalsIgnoreCase("/admin.csv/")) {
                handleAdminCsv(req, resp);
                return;
            }

            // default redirect to admin summary
            resp.sendRedirect(req.getContextPath() + "/reports/admin");
        } catch (Exception ex) {
            ex.printStackTrace();
            resp.sendError(500, "Server error: " + ex.getMessage());
        }
    }

    private void handleStudentHtml(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String sid = req.getParameter("id");
        String semParam = req.getParameter("semester");

        if (sid == null || sid.trim().isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing student id");
            return;
        }

        int studentId;
        try { studentId = Integer.parseInt(sid); } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid student id");
            return;
        }

        Student student = studentDAO.findById(studentId);
        if (student == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Student not found");
            return;
        }

        int semester = -1;
        if (semParam != null && !semParam.isBlank()) {
            try { semester = Integer.parseInt(semParam); } catch (NumberFormatException ignore) {}
        }

        List<Mark> all = markDAO.findByStudent(studentId);
        List<Mark> marks = new ArrayList<>();
        if (semester > 0) {
            for (Mark m : all) if (m.getSemester() == semester) marks.add(m);
        } else {
            marks = all;
        }

        // Build marksWithGrades (map each mark to grade info)
        List<Map<String,Object>> gradeRows = new ArrayList<>();
        GradeScale scale = GradeCalculator.defaultScale();
        for (Mark m : marks) {
            Map<String,Object> r = GradeCalculator.gradeForMark(m, scale);
            r.put("mark", m);
            gradeRows.add(r);
        }
        double gpa = GradeCalculator.calculateGPA(marks, scale);

        req.setAttribute("student", student);
        req.setAttribute("marksWithGrades", gradeRows);
        req.setAttribute("gpa", gpa);
        req.setAttribute("scaleName", scale.getName());
        req.getRequestDispatcher("/student_report.jsp").forward(req, resp);
    }

    private void handleStudentCsv(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String sid = req.getParameter("id");
        if (sid == null || sid.trim().isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing student id");
            return;
        }
        int studentId;
        try { studentId = Integer.parseInt(sid); } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid student id"); return;
        }
        Student student = studentDAO.findById(studentId);
        if (student == null) { resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Student not found"); return; }

        List<Mark> all = markDAO.findByStudent(studentId);

        resp.setContentType("text/csv");
        resp.setCharacterEncoding("UTF-8");
        String filename = "transcript_" + student.getRollNo() + ".csv";
        resp.setHeader("Content-Disposition", "attachment; filename=\"" + filename + "\"");

        try (PrintWriter out = resp.getWriter()) {
            // header
            out.println("Student Roll,Student Name,Subject,Semester,Marks,Max Marks,Credit,Created At");
            for (Mark m : all) {
                String line = String.format("%s,%s,%s,%d,%s,%s,%.2f,%s",
                        escapeCsv(student.getRollNo()),
                        escapeCsv(student.getName()),
                        escapeCsv(m.getSubject()),
                        m.getSemester(),
                        String.valueOf(m.getMarks()),
                        String.valueOf(m.getMaxMarks()),
                        m.getCredit(),
                        m.getCreatedAt() == null ? "" : m.getCreatedAt().toString()
                );
                out.println(line);
            }
        }
    }

    private void handleAdminHtml(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // produce subject/semester avg GPA summary (reuse GradeCalculator)
        List<Mark> all = markDAO.findAll();
        Map<String, List<Mark>> groups = new HashMap<>();
        for (Mark m : all) {
            String key = m.getSubject() + "::" + m.getSemester();
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(m);
        }
        List<Map<String,Object>> summary = new ArrayList<>();
        GradeScale scale = GradeCalculator.defaultScale();
        for (Map.Entry<String, List<Mark>> e : groups.entrySet()) {
            String[] parts = e.getKey().split("::", 2);
            String subject = parts.length > 0 ? parts[0] : "";
            int semester = parts.length > 1 ? Integer.parseInt(parts[1]) : 0;
            double avgGPA = GradeCalculator.calculateGPA(e.getValue(), scale);
            Map<String,Object> row = new HashMap<>();
            row.put("subject", subject);
            row.put("semester", semester);
            row.put("avgGPA", avgGPA);
            summary.add(row);
        }
        req.setAttribute("summary", summary);
        req.setAttribute("scaleName", scale.getName());
        req.getRequestDispatcher("/admin_grade_report.jsp").forward(req, resp);
    }

    private void handleAdminCsv(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        List<Mark> all = markDAO.findAll();
        Map<String, List<Mark>> groups = new HashMap<>();
        for (Mark m : all) {
            String key = m.getSubject() + "::" + m.getSemester();
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(m);
        }
        GradeScale scale = GradeCalculator.defaultScale();

        resp.setContentType("text/csv");
        resp.setCharacterEncoding("UTF-8");
        resp.setHeader("Content-Disposition", "attachment; filename=\"grade_summary.csv\"");

        try (PrintWriter out = resp.getWriter()) {
            out.println("Subject,Semester,AvgGPA");
            for (Map.Entry<String, List<Mark>> e : groups.entrySet()) {
                String[] parts = e.getKey().split("::",2);
                String subject = parts.length>0 ? parts[0] : "";
                int semester = parts.length>1 ? Integer.parseInt(parts[1]) : 0;
                double avg = GradeCalculator.calculateGPA(e.getValue(), scale);
                out.printf("%s,%d,%.2f%n", escapeCsv(subject), semester, avg);
            }
        }
    }

    // tiny CSV escaper (wrap fields that contain comma or quote)
    private String escapeCsv(String s) {
        if (s == null) return "";
        if (s.contains(",") || s.contains("\"") || s.contains("\n")) {
            return "\"" + s.replace("\"", "\"\"") + "\"";
        }
        return s;
    }
}
