package model;

import java.sql.Date;

public class LaundryEntry {

    private int entryId;
    private int studentId;
    private int shirtCount;
    private int pantCount;
    private int tshirtCount;
    private String otherItems;
    private Date dateIn;
    private String status;

    public LaundryEntry() {
    }

    public int getEntryId() {
        return entryId;
    }

    public void setEntryId(int entryId) {
        this.entryId = entryId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getShirtCount() {
        return shirtCount;
    }

    public void setShirtCount(int shirtCount) {
        this.shirtCount = shirtCount;
    }

    public int getPantCount() {
        return pantCount;
    }

    public void setPantCount(int pantCount) {
        this.pantCount = pantCount;
    }

    public int getTshirtCount() {
        return tshirtCount;
    }

    public void setTshirtCount(int tshirtCount) {
        this.tshirtCount = tshirtCount;
    }

    public String getOtherItems() {
        return otherItems;
    }

    public void setOtherItems(String otherItems) {
        this.otherItems = otherItems;
    }

    public Date getDateIn() {
        return dateIn;
    }

    public void setDateIn(Date dateIn) {
        this.dateIn = dateIn;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}