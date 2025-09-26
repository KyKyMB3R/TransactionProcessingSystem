package org.example.model;

import java.math.BigDecimal;

public class Agreement {

    private final int id;
    private final int clientID;
    private BigDecimal balance;

    public Agreement(int id, int clientID) {
        this.id = id;
        this.clientID = clientID;
        balance = BigDecimal.ZERO;
    }

    public int getClientID() {
        return clientID;
    }

    public int getId() {
        return id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void addBalance(BigDecimal balance) { setBalance(this.balance.add(balance));}

    public void subtractBalance(BigDecimal balance) { setBalance(this.balance.subtract(balance)); }

    public String getAllInfo() {
        return "Договор клиента ID: " + clientID + ". Баланс: " + balance;
    }
}
