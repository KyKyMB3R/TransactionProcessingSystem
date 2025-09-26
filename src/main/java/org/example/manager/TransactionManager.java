package org.example.manager;

import org.example.core.TransactionDirectionCode;
import org.example.core.TransactionStatusCode;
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
    private static int counterTransactionId = 1;
    private static int counterTransactionChainId = 1;
    TransactionWorkflowManager transactionWorkflowManager = new TransactionWorkflowManager();

    public static void clear() {
        transactionStore.clear();
        counterTransactionId = 1;
    }

    public static int getCounterTransactionChainId() {
        return counterTransactionChainId;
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

    public static void setCounterTransactionChainId(int counterTransactionChainId) {
        TransactionManager.counterTransactionChainId = counterTransactionChainId;
    }

    public void createTransaction(TransactionDirectionCode direction, TransactionTypeCode type,
                                  Agreement originatorAgreement, Agreement receiverAgreement,
                                  BigDecimal transactionAmount) {
        if (transactionAmount == null || transactionAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма транзакции должна быть положительной");
        }
        Transaction transaction = new Transaction(
                counterTransactionId++, direction, type, originatorAgreement, receiverAgreement, transactionAmount);
        transactionStore.put(transaction.getOperationId(), transaction);
        transactionWorkflowManager.addTransactionToChain(transaction);
    }

    public void createTransaction(int lastOperationID, TransactionDirectionCode transactionDirectionCode,
                                  BigDecimal transactionAmount) {
        if (transactionAmount == null || transactionAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма транзакции должна быть положительной");
        }
        if (findTransactionByID(lastOperationID) == null) {
            throw new IllegalArgumentException("Операция которую Вы хотите скорректировать - не найдена");
        }
        if (findTransactionByID(lastOperationID).getStatus() == TransactionStatusCode.FINISHED ||
                findTransactionByID(lastOperationID).getStatus() == TransactionStatusCode.REJECTED) {
            throw new IllegalArgumentException("Операция которую Вы хотите скорректировать - завершена или отклонена");
        }
        Transaction lastTransaction = findTransactionByID(lastOperationID);
        Transaction transaction = new Transaction(
                counterTransactionId++, lastOperationID, transactionDirectionCode, lastTransaction.getType(),
                lastTransaction.getOriginatorAgreement(), lastTransaction.getReceiverAgreement(), transactionAmount);
        transactionStore.put(transaction.getOperationId(), transaction);
        transactionWorkflowManager.addTransactionToChain(transaction);
    }
}

