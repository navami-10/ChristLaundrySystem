package model;

public class Student extends Person {

    private int studentId;
    private String department;
    private String hostelRoom;

    public Student() {
    }

    public Student(int studentId, String name, String phone, String department, String hostelRoom) {
        super(name, phone);
        this.studentId = studentId;
        this.department = department;
        this.hostelRoom = hostelRoom;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getHostelRoom() {
        return hostelRoom;
    }

    public void setHostelRoom(String hostelRoom) {
        this.hostelRoom = hostelRoom;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Department: " + department);
        System.out.println("Hostel Room: " + hostelRoom);
    }
}