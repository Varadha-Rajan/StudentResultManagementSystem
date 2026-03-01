package model;

public class Student {
    private int id;
    private String rollNo;
    private String name;
    private java.sql.Date dob;

    public Student() {}

    public Student(int id, String rollNo, String name, java.sql.Date dob) {
        this.id = id;
        this.rollNo = rollNo;
        this.name = name;
        this.dob = dob;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public java.sql.Date getDob() { return dob; }
    public void setDob(java.sql.Date dob) { this.dob = dob; }
}
