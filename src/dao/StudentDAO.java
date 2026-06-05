package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Student;
import util.DBConnection;

public class StudentDAO {

    // ADD STUDENT
    public void addStudent(Student student) {
        String query = "INSERT INTO students (student_name, department, phone, hostel_room) VALUES (?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getDepartment());
            pstmt.setString(3, student.getPhone());
            pstmt.setString(4, student.getHostelRoom());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // VIEW ALL STUDENTS
    public void viewStudents() {
        String query = "SELECT * FROM students";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                System.out.println("----------------------------");
                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Hostel Room: " + rs.getString("hostel_room"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE STUDENT
    public void updateStudent(Student student) {
        String query = "UPDATE students SET student_name=?, department=?, phone=?, hostel_room=? WHERE student_id=?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getDepartment());
            pstmt.setString(3, student.getPhone());
            pstmt.setString(4, student.getHostelRoom());
            pstmt.setInt(5, student.getStudentId());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int studentId) {

    String deleteLaundryQuery =
            "DELETE FROM laundry_entries WHERE student_id=?";

    String deleteStudentQuery =
            "DELETE FROM students WHERE student_id=?";

    try {
        Connection conn = DBConnection.getConnection();

        // delete laundry records first
        PreparedStatement pstmt1 =
                conn.prepareStatement(deleteLaundryQuery);

        pstmt1.setInt(1, studentId);
        pstmt1.executeUpdate();

        // delete student
        PreparedStatement pstmt2 =
                conn.prepareStatement(deleteStudentQuery);

        pstmt2.setInt(1, studentId);

        int rows = pstmt2.executeUpdate();

        if (rows > 0) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student ID not found!");
        }

    } catch (SQLException e) {
        System.out.println("Delete operation failed!");
    }
}
        }
    
