package org.example.model;


import java.util.ArrayList;
import java.util.List;

public class Client {
    private static int counter = 1;

    private final int id;
    private String firstName;
    private String lastName;
    private final List<Agreement> agreements = new ArrayList<>();

    public Client(String firstName, String lastName) {
        this.id = counter++;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public void addAgreement(Agreement agreement) {
        agreements.add(agreement);
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}
