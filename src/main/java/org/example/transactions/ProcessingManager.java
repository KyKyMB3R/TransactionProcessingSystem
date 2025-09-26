package org.example.transactions;

import org.example.core.ErrorCode;
import org.example.core.Result;
import org.example.manager.TransactionManager;
import org.example.model.Transaction;
import org.example.transactions.checkers.BalanceChecker;

import java.math.BigDecimal;

public class ProcessingManager {

    OriginalTransactionProcessor orig = new OriginalTransactionProcessor();
    AdjustmentTransactionProcessor adj = new AdjustmentTransactionProcessor();
    ReversTransactionProcessor rev = new ReversTransactionProcessor();
    IncrementTransactionProcessor inc = new IncrementTransactionProcessor();
    BalanceChecker balanceChecker = new BalanceChecker();

    public Result processingTransactions(int transactionID) {
        if (TransactionManager.findTransactionByID(transactionID) == null) {
            return new Result("Ошибка: транзакции с ID: " + transactionID + " не существует", ErrorCode.TRANSACTION_NOT_FOUND);
        }
        Transaction transaction = TransactionManager.findTransactionByID(transactionID);
        if (balanceChecker.checkBalance(TransactionManager.findTransactionByID(transactionID)).getCode() == ErrorCode.BALANCE_TOO_LOW) {
            return new Result("Ошибка: баланс клиента меньше суммы транзакции", ErrorCode.BALANCE_TOO_LOW);
        }
        BigDecimal receiverBalance = transaction.getReceiverAgreement().getBalance();
        BigDecimal originatorBalance = transaction.getOriginatorAgreement().getBalance();

        switch (transaction.getDirection()) {
            case ADJUSTMENT -> adj.processingTransactions(transaction);
            case ORIGINAL -> orig.processingTransactions(transaction);
            case REVERSE -> rev.processingTransactions(transaction);
            case INCREMENT -> inc.processingTransactions(transaction);
            default -> {
                return new Result("Ошибка: неправильное направление транзакции", ErrorCode.BAD_ARGUMENT);
            }
        }
        Result result = balanceChecker.trackBalanceChanges(transaction, receiverBalance, originatorBalance);
        return result;
    }
}
