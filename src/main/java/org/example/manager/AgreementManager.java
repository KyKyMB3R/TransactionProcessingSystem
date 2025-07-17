package org.example.manager;

import org.example.model.Agreement;
import org.example.model.Client;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgreementManager {
    private static final Map<Integer, Agreement> agreementStore = new HashMap<>();
    private static int idCounterAgreement = 1;

    public static Agreement createAgreement(int clientID) {
        Agreement agreement = new Agreement(idCounterAgreement++, clientID);
        agreementStore.put(agreement.getId(), agreement);
        ClientManager.findClientByID(clientID).isAgreementCreated();
        return agreement;
    }


    public static Agreement tryFindAgreementByClientId(int id) {
        return agreementStore.get(id);
    }

    public static int findAgreementByClientID(int id) {
        for(Agreement agreement : agreementStore.values()) {
            if(agreement.getClientID() == id) {
                return agreement.getId();
            }
        }
        return 0;
    }

    public static List<Agreement> getAll() {
        return agreementStore.values()
                .stream()
                .sorted(Comparator.comparingInt(Agreement::getId))
                .toList();
    }
    public static void clear() {
        agreementStore.clear();
        idCounterAgreement = 1;
    }


}
