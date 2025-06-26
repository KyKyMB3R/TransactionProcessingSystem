package org.example.storage;

import org.example.model.Agreement;

import java.util.HashMap;
import java.util.Map;

public class AgreementStorage {
    private static final Map<Integer, Agreement> agreements = new HashMap<>();

    public static void save(Agreement agreement) {
        agreements.put(agreement.getId(), agreement);
    }
}
