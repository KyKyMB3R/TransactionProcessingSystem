package org.example.transactions;

import org.example.core.TransactionTypeCode;
import org.example.model.Transaction;

import java.math.BigDecimal;

public class ProcessingOriginalTransaction {
    public static void processing(Transaction transaction) {
        if (transaction.getType() == TransactionTypeCode.DEBIT) {
            transaction.getOriginatorAgreement()
                    .setBalance(transaction.getOriginatorAgreement().getBalance().subtract(transaction.getTransactionAmount()));
            transaction.getReceiverAgreement()
                    .setBalance(transaction.getReceiverAgreement().getBalance().add(transaction.getTransactionAmount()));
        } else if (transaction.getType() == TransactionTypeCode.CREDIT) {
            transaction.getReceiverAgreement()
                    .setBalance(transaction.getReceiverAgreement().getBalance().subtract(transaction.getTransactionAmount()));
            transaction.getOriginatorAgreement()
                    .setBalance(transaction.getOriginatorAgreement().getBalance().add(transaction.getTransactionAmount()));
        }
    }
}
