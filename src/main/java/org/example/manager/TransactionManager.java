package org.example.manager;

import org.example.core.TransactionCode;
import org.example.model.Agreement;
import org.example.model.Transaction;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionManager {
    private static final Map<Integer, Transaction> transactionStore = new HashMap<>();
    private static int idCounterTransaction = 1;

    public static Transaction createTransaction(TransactionCode direction, TransactionCode type, Agreement originatorAgreement,
                                                Agreement receiverAgreement, BigDecimal transactionAmount) {
        if (transactionAmount == null || transactionAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive");
        }
        Transaction transaction = new Transaction(
                idCounterTransaction++, direction, type, originatorAgreement, receiverAgreement, transactionAmount);
        transactionStore.put(transaction.getIdOperation(), transaction);
        transaction.setIdLastOperation(transaction.getIdOperation());
        return transaction;
    }

    public static List<Transaction> getAll() {
        return transactionStore.values()
                .stream()
                .sorted(Comparator.comparingInt(Transaction::getIdOperation))
                .toList();
    }

    public static void clear() {
        transactionStore.clear();
        idCounterTransaction = 1;
    }
}

