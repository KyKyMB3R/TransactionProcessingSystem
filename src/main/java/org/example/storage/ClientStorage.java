package org.example.storage;


import org.example.manager.ClientManager;
import org.example.model.Client;

import java.util.HashMap;
import java.util.Map;

public class ClientStorage {
    private static final Map<Integer, Client> clients = new HashMap<>();

    public static void save(Client client) {
        clients.put(client.getId(), client);
    }

    public static Client findById(int id) {
        return clients.get(id - 1);
    }

    public static ClientManager getManager() {
        return null;
    }
}
