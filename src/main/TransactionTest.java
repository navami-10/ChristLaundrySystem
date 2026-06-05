package main;

import java.sql.Date;

import dao.LaundryTransactionDAO;
import model.LaundryTransaction;

public class TransactionTest {
    public static void main(String[] args) {

        LaundryTransaction transaction = new LaundryTransaction();

        transaction.setEntryId(1);
        transaction.setDateOut(new Date(System.currentTimeMillis()));
        transaction.setRemarks("Collected by student");

        LaundryTransactionDAO dao = new LaundryTransactionDAO();

        dao.markLaundryOut(transaction);
    }
}