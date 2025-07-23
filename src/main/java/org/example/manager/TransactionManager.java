package org.example.manager;

import org.example.core.TransactionDirectionCode;
import org.example.core.TransactionTypeCode;
import org.example.model.Agreement;
import org.example.model.Transaction;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionManager {
    private static final Map<Integer, Transaction> transactionStore = new HashMap<>();
    private static int сounterTransactionId = 1;


    public static Transaction createTransaction(TransactionDirectionCode direction, TransactionTypeCode type, Agreement originatorAgreement,
                                                Agreement receiverAgreement, BigDecimal transactionAmount) {
        if (transactionAmount == null || transactionAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive");
        }
        Transaction transaction = new Transaction(
                сounterTransactionId++, direction, type, originatorAgreement, receiverAgreement, transactionAmount);
        transactionStore.put(transaction.getOperationId(), transaction);
        return transaction;
    }

    public static List<Transaction> getAll() {
        return transactionStore.values()
                .stream()
                .sorted(Comparator.comparingInt(Transaction::getOperationId))
                .toList();
    }

    public static Transaction findTransactionByID(int id) {
        return transactionStore.get(id);
    }

    public static void clear() {
        transactionStore.clear();
        сounterTransactionId = 1;
    }
}

