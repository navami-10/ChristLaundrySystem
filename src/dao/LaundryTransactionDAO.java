package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.LaundryTransaction;
import util.DBConnection;

public class LaundryTransactionDAO {

    public void markLaundryOut(LaundryTransaction transaction) {

        String insertQuery =
                "INSERT INTO laundry_transactions (entry_id, date_out, remarks) VALUES (?, ?, ?)";

        String updateQuery =
                "UPDATE laundry_entries SET status='OUT' WHERE entry_id=?";

        try {
            Connection conn = DBConnection.getConnection();

            // insert transaction
            PreparedStatement pstmt1 = conn.prepareStatement(insertQuery);

            pstmt1.setInt(1, transaction.getEntryId());
            pstmt1.setDate(2, transaction.getDateOut());
            pstmt1.setString(3, transaction.getRemarks());

            pstmt1.executeUpdate();

            // update status
            PreparedStatement pstmt2 = conn.prepareStatement(updateQuery);

            pstmt2.setInt(1, transaction.getEntryId());

            pstmt2.executeUpdate();

            System.out.println("Laundry marked as OUT successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}