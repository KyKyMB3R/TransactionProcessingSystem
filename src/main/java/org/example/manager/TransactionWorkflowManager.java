package org.example.manager;

import org.example.core.TransactionDirectionCode;
import org.example.model.Transaction;

import java.util.ArrayList;
import java.util.List;

public class TransactionWorkflowManager {
    List<Integer> transactionChain = new ArrayList<>();
    private final List<List<Integer>> transactionChainStore = new ArrayList<>();

    public void addTransactionToChain(Transaction transaction) {
        if (transaction.getDirection() == TransactionDirectionCode.ORIGINAL) {
            transactionChain.add(transaction.getOperationId());
            transactionChainStore.add(transactionChain);
        } else {
            transactionChainStore.stream()
                    .filter(chain -> !chain.isEmpty() && chain.get(chain.size() - 1) == transaction.getLastOperationId())
                    .map(chain -> transaction).toList().add(transaction);

        }
    }
    public List<List<Integer>> findChainById(int operationId) {
        return transactionChainStore.stream()
                .filter(chain -> chain.contains(operationId))
                .toList();
    }
}
