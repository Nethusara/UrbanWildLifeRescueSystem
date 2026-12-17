package model;

public abstract class Person {

    protected String name;
    protected String contactNumber;
    protected String email;

    public Person(String name, String contactNumber, String email) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    public String getDetails() {
        return name + " - " + contactNumber + " - " + email;
    }

    public String getContactInfo() {
        return contactNumber + " / " + email;
    }
}