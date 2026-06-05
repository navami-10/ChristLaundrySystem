package main;

import java.sql.Date;

import dao.LaundryEntryDAO;
import model.LaundryEntry;

public class LaundryTest {
    public static void main(String[] args) {

        LaundryEntry entry = new LaundryEntry();

        entry.setStudentId(2);
        entry.setShirtCount(3);
        entry.setPantCount(2);
        entry.setTshirtCount(4);
        entry.setOtherItems("Bedsheet");
        entry.setDateIn(new Date(System.currentTimeMillis()));
        entry.setStatus("IN");

        LaundryEntryDAO dao = new LaundryEntryDAO();

        dao.addLaundryEntry(entry);

        dao.viewLaundryEntries();
    }
}