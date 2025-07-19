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
    private static int idCounterTransaction = 1;
    private static int idLastOperation = 0;

    public static Transaction createTransaction(TransactionDirectionCode direction, TransactionTypeCode type, Agreement originatorAgreement,
                                                Agreement receiverAgreement, BigDecimal transactionAmount) {
        if (transactionAmount == null || transactionAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive");
        }
        Transaction transaction = new Transaction(
                idCounterTransaction++, direction, type, originatorAgreement, receiverAgreement, transactionAmount);
        transactionStore.put(transaction.getOperationId(), transaction);
        idLastOperation = transaction.getOperationId();
        return transaction;
    }

    public static int getIdLastOperation() {
        return idLastOperation;
    }

    public static void setIdLastOperation(int idLastOperation) {
        TransactionManager.idLastOperation = idLastOperation;
    }

    public static List<Transaction> getAll() {
        return transactionStore.values()
                .stream()
                .sorted(Comparator.comparingInt(Transaction::getOperationId))
                .toList();
    }

    public static void clear() {
        transactionStore.clear();
        idCounterTransaction = 1;
    }
}

