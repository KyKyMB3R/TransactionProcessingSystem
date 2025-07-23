package org.example.transactions;

import org.example.core.ErrorCode;
import org.example.core.Result;
import org.example.core.TransactionDirectionCode;
import org.example.core.TransactionTypeCode;
import org.example.manager.TransactionManager;
import org.example.model.Transaction;

import java.math.BigDecimal;

public class OriginalTransactionProcessor {
    public Result processingTransactions(int transactionID) {
        if (TransactionManager.findTransactionByID(transactionID) == null) {
            return new Result("Ошибка: транзакции с ID: " + transactionID + " не существует",
                    ErrorCode.TRANSACTION_NOT_FOUND);
        }

        Transaction transaction = TransactionManager.findTransactionByID(transactionID);


        switch (transaction.getDirection()) {
            case TransactionDirectionCode.ORIGINAL -> {
                BigDecimal receiverBalance = transaction.getReceiverAgreement().getBalance();
                BigDecimal originatorBalance = transaction.getOriginatorAgreement().getBalance();
                if (transaction.getType() == TransactionTypeCode.DEBIT) {
                    if (transaction.getOriginatorAgreement().getBalance()
                            .compareTo(transaction.getTransactionAmount()) == -1) {
                        return new Result("Ошибка: баланс клиента меньше суммы транзакции",
                                ErrorCode.BALANCE_TOO_LOW);
                    }
                } else if (transaction.getType() == TransactionTypeCode.CREDIT) {
                    if (transaction.getReceiverAgreement().getBalance()
                            .compareTo(transaction.getTransactionAmount()) == -1) {
                        return new Result("Ошибка: баланс клиента меньше суммы транзакции",
                                ErrorCode.BALANCE_TOO_LOW);
                    }
                }
                process(transaction);
                if (receiverBalance != TransactionManager.findTransactionByID(transactionID).getReceiverAgreement()
                        .getBalance() && originatorBalance != TransactionManager.findTransactionByID(transactionID).getOriginatorAgreement()
                        .getBalance()) {
                    return new Result("Операция прошла успешно", ErrorCode.OK);
                }
            }
            default -> {
                return new Result("Ошибка: неправльное направление транзакции", ErrorCode.BAD_ARGUMENT);
            }
        }
        return new Result("Ошибка", ErrorCode.UNKNOWN_COMMAND);
    }
    public static void process(Transaction transaction) {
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
