package org.example.storage;


import org.example.manager.ClientManager;
import org.example.model.Client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClientStorage {
    private static final Map<Integer, Client> clients = new HashMap<>();
    private static ClientManager clientManager;

    public static void save(Client client) {
        clients.put(client.getId(), client);
    }

    public static Client findById(int id) {
        return clients.get(id - 1);
    }

    private static final ClientManager manager = new ClientManager();

    public static ClientManager getManager() {
        return manager;
    }

    public static void delete(int id) {
        clients.remove(id);
    }

    public static void edit(int id, ArrayList<String> editArgs) {
        clients.get(id - 1).setFirstName(editArgs.get(0));
        clients.get(id - 1).setLastName(editArgs.get(1));
        clients.get(id - 1).setPatronymic(editArgs.get(2));
    }

    public static List<Client> getAll() {
        return new ArrayList<>(clients.values());
    }
}
