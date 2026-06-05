package main;

import dao.StudentDAO;
import model.Student;

public class StudentTest {
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // CREATE
        Student student = new Student();
        student.setName("Navami");
        student.setDepartment("MCA");
        student.setPhone("9876543210");
        student.setHostelRoom("A-204");

        dao.addStudent(student);

        // READ
        System.out.println("\nALL STUDENTS:");
        dao.viewStudents();

        // UPDATE
        Student updatedStudent = new Student();
        updatedStudent.setStudentId(1);
        updatedStudent.setName("Navami B S");
        updatedStudent.setDepartment("MCA");
        updatedStudent.setPhone("9999999999");
        updatedStudent.setHostelRoom("B-305");

        dao.updateStudent(updatedStudent);

        System.out.println("\nAFTER UPDATE:");
        dao.viewStudents();

        // DELETE
        dao.deleteStudent(1);

        System.out.println("\nAFTER DELETE:");
        dao.viewStudents();
    }
}