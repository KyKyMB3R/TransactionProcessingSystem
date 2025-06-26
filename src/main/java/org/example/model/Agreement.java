package org.example.model;

public class Agreement {
    private static int counter = 1;

    private final int id;
    private final Client client;

    public Agreement(Client client) {
        this.id = counter++;
        this.client = client;
    }

    public int getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }
}
