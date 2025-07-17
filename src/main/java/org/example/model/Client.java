package org.example.model;

public class Client {

    private final int id;
    private String firstName;
    private String lastName;
    private String patronymic;
    private boolean agreementCreated;

    public Client(int id, String firstName, String lastName) {
        this(id, firstName, lastName, null);
    }

    public Client(int id, String firstName, String lastName, String patronymic) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.patronymic = patronymic;
        agreementCreated = false;
    }

    public void isAgreementCreated() {
        agreementCreated = true;
    }

    public boolean hasAgreement() {
        return agreementCreated;
    }



    public int getId() {
        return id;
    }

    public String getFullName() {
        if (patronymic != null && !patronymic.isBlank()) {
            return firstName + " " + lastName + " " + patronymic;
        }
        return firstName + " " + lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPatronymic(String patronymic) {
        this.patronymic = patronymic;
    }
}