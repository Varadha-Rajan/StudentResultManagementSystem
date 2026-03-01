package model;

import java.sql.Timestamp;

public class Mark {
    private int id;
    private int studentId;
    private String subject;
    private int semester;
    private int marks;
    private int maxMarks;
    private double credit;
    private Timestamp createdAt;   // NEW: timestamp for when the record was created

    public Mark() {}

    public Mark(int id, int studentId, String subject, int semester, int marks, int maxMarks, double credit, Timestamp createdAt) {
        this.id = id;
        this.studentId = studentId;
        this.subject = subject;
        this.semester = semester;
        this.marks = marks;
        this.maxMarks = maxMarks;
        this.credit = credit;
        this.createdAt = createdAt;
    }

    // getters / setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }

    public int getMaxMarks() { return maxMarks; }
    public void setMaxMarks(int maxMarks) { this.maxMarks = maxMarks; }

    public double getCredit() { return credit; }
    public void setCredit(double credit) { this.credit = credit; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
