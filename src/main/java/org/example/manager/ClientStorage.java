package org.example.manager;

public class ClientStorage {
    private static final ClientManager manager = new ClientManager();

    public static ClientManager getManager() {
        return manager;
    }
}
