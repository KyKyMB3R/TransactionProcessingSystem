package org.example.manager;

import org.example.model.Agreement;
import org.example.model.Client;

import java.util.*;

public class ClientManager {
    private static final Map<Integer, Client> clientStore = new HashMap<>();

    private static int idCounterClient = 1;


    public static Client createClient(String first, String last, String patronymic) {
        Client client = new Client(idCounterClient++, first, last, patronymic);
        clientStore.put(client.getId(), client);
        return client;
    }


    public static void clear() {
        clientStore.clear();
        idCounterClient = 1;
    }

    public static boolean deleteClient(int id) {
        return clientStore.remove(id) != null;
    }

    public static Client findClientByID(int id) {
        return clientStore.get(id);
    }

    public static boolean edit(int id, String first, String last, String patronymic) {
        Client client = clientStore.get(id);
        if (client == null) return false;
        if (first != null) client.setFirstName(first);
        if (last != null) client.setLastName(last);
        if (patronymic != null) client.setPatronymic(patronymic);
        return true;
    }

    public static List<Client> getAll() {
        return clientStore.values()
                .stream()
                .sorted(Comparator.comparingInt(Client::getId))
                .toList();
    }
}
