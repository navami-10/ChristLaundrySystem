package main;

import java.sql.Date;
import java.util.Scanner;

import dao.LaundryEntryDAO;
import dao.LaundryTransactionDAO;
import dao.StudentDAO;
import model.LaundryEntry;
import model.LaundryTransaction;
import model.Student;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAO();
        LaundryEntryDAO laundryDAO = new LaundryEntryDAO();
        LaundryTransactionDAO transactionDAO = new LaundryTransactionDAO();

        while (true) {

            System.out.println("\n===== CHRIST UNIVERSITY LAUNDRY SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Laundry Entry");
            System.out.println("4. View Laundry Entries");
            System.out.println("5. Mark Laundry OUT");
            System.out.println("6. Delete Student");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Student student = new Student();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    student.setName(sc.nextLine());

                    System.out.print("Enter Department: ");
                    student.setDepartment(sc.nextLine());

                    System.out.print("Enter Phone: ");
                    student.setPhone(sc.nextLine());

                    System.out.print("Enter Hostel Room: ");
                    student.setHostelRoom(sc.nextLine());

                    studentDAO.addStudent(student);
                    break;

                case 2:
                    studentDAO.viewStudents();
                    break;

                case 3:
                    LaundryEntry entry = new LaundryEntry();

                    System.out.print("Enter Student ID: ");
                    entry.setStudentId(sc.nextInt());

                    System.out.print("Enter Shirt Count: ");
                    entry.setShirtCount(sc.nextInt());

                    System.out.print("Enter Pant Count: ");
                    entry.setPantCount(sc.nextInt());

                    System.out.print("Enter T-Shirt Count: ");
                    entry.setTshirtCount(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Other Items: ");
                    entry.setOtherItems(sc.nextLine());

                    entry.setDateIn(new Date(System.currentTimeMillis()));
                    entry.setStatus("IN");

                    laundryDAO.addLaundryEntry(entry);
                    break;

                case 4:
                    laundryDAO.viewLaundryEntries();
                    break;

                case 5:
                    LaundryTransaction transaction = new LaundryTransaction();

                    System.out.print("Enter Laundry Entry ID: ");
                    transaction.setEntryId(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Remarks: ");
                    transaction.setRemarks(sc.nextLine());

                    transaction.setDateOut(new Date(System.currentTimeMillis()));

                    transactionDAO.markLaundryOut(transaction);
                    break;

                case 6:
                    System.out.print("Enter Student ID to Delete: ");
                    int studentId = sc.nextInt();

                    studentDAO.deleteStudent(studentId);
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}