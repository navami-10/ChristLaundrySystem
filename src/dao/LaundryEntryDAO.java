package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.LaundryEntry;
import util.DBConnection;

public class LaundryEntryDAO {

    // ADD LAUNDRY ENTRY
    public void addLaundryEntry(LaundryEntry entry) {
        String query = "INSERT INTO laundry_entries (student_id, shirt_count, pant_count, tshirt_count, other_items, date_in, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, entry.getStudentId());
            pstmt.setInt(2, entry.getShirtCount());
            pstmt.setInt(3, entry.getPantCount());
            pstmt.setInt(4, entry.getTshirtCount());
            pstmt.setString(5, entry.getOtherItems());
            pstmt.setDate(6, entry.getDateIn());
            pstmt.setString(7, entry.getStatus());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Laundry entry added successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // VIEW ALL ENTRIES
    public void viewLaundryEntries() {
        String query = "SELECT * FROM laundry_entries";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                System.out.println("-----------------------------");
                System.out.println("Entry ID: " + rs.getInt("entry_id"));
                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Shirts: " + rs.getInt("shirt_count"));
                System.out.println("Pants: " + rs.getInt("pant_count"));
                System.out.println("T-Shirts: " + rs.getInt("tshirt_count"));
                System.out.println("Other Items: " + rs.getString("other_items"));
                System.out.println("Date In: " + rs.getDate("date_in"));
                System.out.println("Status: " + rs.getString("status"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}