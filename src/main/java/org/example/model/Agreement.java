package org.example.model;

public class Agreement {

    private final int id;
    private final int clientID;
    private int balance;

    public Agreement(int id, int clientID) {
        this.id = id;
        this.clientID = clientID;
        balance = 0;
    }

    public int getAgreementID() {
        return id;
    }

    public int getClientID() {
        return clientID;
    }

    public int getId() {
        return id;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public String getAllInfo() {
        return "Договор клиента ID: " + clientID + ". Баланс: " + balance;
    }
}
