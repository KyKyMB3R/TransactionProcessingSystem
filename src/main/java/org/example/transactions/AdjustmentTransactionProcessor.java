package org.example.transactions;

import org.example.core.TransactionTypeCode;
import org.example.model.Transaction;

public class AdjustmentTransactionProcessor implements IProcess {

    public void processingTransactions(Transaction transaction) {
        if (transaction.getType() == TransactionTypeCode.CREDIT) {
            transaction.getReceiverAgreement().addBalance(transaction.getTransactionAmount());
            transaction.getOriginatorAgreement().subtractBalance(transaction.getTransactionAmount());
        } else if (transaction.getType() == TransactionTypeCode.DEBIT) {
            transaction.getOriginatorAgreement().addBalance(transaction.getTransactionAmount());
            transaction.getReceiverAgreement().subtractBalance(transaction.getTransactionAmount());
        }
    }
}