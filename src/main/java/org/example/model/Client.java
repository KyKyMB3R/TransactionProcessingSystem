package org.example.model;


import java.util.ArrayList;
import java.util.List;

public class Client {
    private static int counter = 1;

    private final int id;
    private final String firstName;
    private final String lastName;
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
        return  firstName + " " + lastName;
    }

    public void addAgreement(Agreement agreement) {
        agreements.add(agreement);
    }
}
