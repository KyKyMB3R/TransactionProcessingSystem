package org.example.manager;

import org.example.model.Client;

import java.util.*;

public class ClientManager {
    private static final Map<Integer, Client> store = new HashMap<>();
    private static int idCounter = 1;


    public static Client create(String first, String last, String patronymic) {
        Client client = new Client(idCounter++, first, last, patronymic);
        store.put(client.getId(), client);
        return client;
    }

    public static void clear() {
        store.clear();
        idCounter = 1;
    }

    public static boolean delete(int id) {
        return store.remove(id) != null;
    }

    public static Client findByID(int id) {
        return store.get(id);
    }

    public static boolean edit(int id, String first, String last, String patronymic) {
        Client client = store.get(id);
        if (client == null) return false;
        if (first != null) client.setFirstName(first);
        if (last != null) client.setLastName(last);
        if (patronymic != null) client.setPatronymic(patronymic);
        return true;
    }

    public static List<Client> getAll() {
        return store.values()
                .stream()
                .sorted(Comparator.comparingInt(Client::getId))
                .toList();
    }
}
