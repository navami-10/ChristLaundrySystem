package model;

public class Person {

    protected String name;
    protected String phone;

    public Person() {
    }

    public Person(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
    }
}