package servlet;

import dao.StudentDAO;
import dao.UserDAO;
import model.Student;
import model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/admin/students")
public class AdminStudentServlet extends HttpServlet {
    private final StudentDAO studentDAO = new StudentDAO();
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        try {
            if ("add".equalsIgnoreCase(action)) {
                // --- ADD STUDENT ---
                String rollNo = req.getParameter("roll_no").trim();
                String name = req.getParameter("name").trim();
                String dobStr = req.getParameter("dob");

                Student s = new Student();
                s.setRollNo(rollNo);
                s.setName(name);

                if (dobStr != null && !dobStr.isEmpty()) {
                    try {
                        s.setDob(Date.valueOf(dobStr));
                    } catch (Exception e) {
                        System.out.println("Invalid DOB");
                    }
                }

                boolean inserted = studentDAO.insert(s);
                if (inserted) {
                    // Find inserted student to get ID
                    Student created = studentDAO.findByRollNo(rollNo);
                    Integer studentId = created != null ? created.getId() : null;

                    // Create login for the student
                    User u = new User();
                    u.setUsername(rollNo);
                    u.setPassword("student123");
                    u.setFullName(name);
                    u.setRole("STUDENT");
                    u.setStudentId(studentId);

                    userDAO.registerUser(u);
                }
            }
            else if ("delete".equalsIgnoreCase(action)) {
                // --- DELETE STUDENT ---
                int id = Integer.parseInt(req.getParameter("id"));
                studentDAO.delete(id);
                // also delete linked user
                userDAO.deleteByStudentId(id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        resp.sendRedirect(req.getContextPath() + "/admin_students.jsp");
    }
}
