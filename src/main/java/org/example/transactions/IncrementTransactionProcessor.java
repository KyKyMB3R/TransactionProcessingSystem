package org.example.transactions;

import org.example.core.Result;
import org.example.core.TransactionTypeCode;
import org.example.model.Transaction;

public class IncrementTransactionProcessor implements IProcess{

    @Override
    public void processingTransactions(Transaction transaction) {
        if (transaction.getType() == TransactionTypeCode.DEBIT) {
            transaction.getOriginatorAgreement().subtractBalance(transaction.getTransactionAmount());
            transaction.getReceiverAgreement().addBalance(transaction.getTransactionAmount());
        } else if (transaction.getType() == TransactionTypeCode.CREDIT) {
            transaction.getOriginatorAgreement().addBalance(transaction.getTransactionAmount());
            transaction.getReceiverAgreement().subtractBalance(transaction.getTransactionAmount());
        }
    }
}
