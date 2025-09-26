package org.example.transactions.checkers;

import org.example.core.ErrorCode;
import org.example.core.Result;
import org.example.core.TransactionTypeCode;
import org.example.model.Transaction;

import java.math.BigDecimal;

public class BalanceChecker {
    Result result = new Result(" ", ErrorCode.BALANCE_POSITIVE);;

    public Result checkBalance(Transaction transaction) {

        switch (transaction.getDirection()) {
            case INCREMENT -> checkIncrement(transaction);
            case REVERSE -> checkRevers(transaction);
            case ORIGINAL -> checkOriginal(transaction);
            case ADJUSTMENT -> checkAdjustment(transaction);
            default -> {
                return result = new Result("Ошибка: неправильное направление транзакции", ErrorCode.BAD_ARGUMENT);
            }
        }
        return result;
    }

    public void checkAdjustment(Transaction transaction) {
        if (transaction.getType() == TransactionTypeCode.CREDIT) {
            if (transaction.getOriginatorAgreement().getBalance().compareTo(transaction.getTransactionAmount()) < 0) {
                result = new Result("Ошибка: баланс клиента меньше суммы транзакции", ErrorCode.BALANCE_TOO_LOW);
            }
        } else if (transaction.getType() == TransactionTypeCode.DEBIT) {
            if (transaction.getReceiverAgreement().getBalance().compareTo(transaction.getTransactionAmount()) < 0) {
                result = new Result("Ошибка: баланс клиента меньше суммы транзакции", ErrorCode.BALANCE_TOO_LOW);
            }
        }
    }

    public void checkOriginal(Transaction transaction) {
        if (transaction.getType() == TransactionTypeCode.CREDIT) {
            if (transaction.getReceiverAgreement().getBalance().compareTo(transaction.getTransactionAmount()) < 0) {
                result = new Result("Ошибка: баланс клиента меньше суммы транзакции", ErrorCode.BALANCE_TOO_LOW);
            }
        } else if (transaction.getType() == TransactionTypeCode.DEBIT) {
            if (transaction.getOriginatorAgreement().getBalance().compareTo(transaction.getTransactionAmount()) < 0) {
                result = new Result("Ошибка: баланс клиента меньше суммы транзакции", ErrorCode.BALANCE_TOO_LOW);
            }
        } else {
            result = new Result(" ", ErrorCode.BALANCE_POSITIVE);
        }
    }


    public void checkRevers(Transaction transaction) {
        if (transaction.getType() == TransactionTypeCode.CREDIT) {
            if (transaction.getReceiverAgreement().getBalance().compareTo(transaction.getTransactionAmount()) < 0) {
                result = new Result("Ошибка: баланс клиента меньше суммы транзакции", ErrorCode.BALANCE_TOO_LOW);
            }
        } else if (transaction.getType() == TransactionTypeCode.DEBIT) {
            if (transaction.getOriginatorAgreement().getBalance().compareTo(transaction.getTransactionAmount()) < 0) {
                result = new Result("Ошибка: баланс клиента меньше суммы транзакции", ErrorCode.BALANCE_TOO_LOW);
            }
        } else {
            result = new Result(" ", ErrorCode.BALANCE_POSITIVE);
        }
    }

    public void checkIncrement(Transaction transaction) {
        if (transaction.getType() == TransactionTypeCode.CREDIT) {
            if (transaction.getReceiverAgreement().getBalance().compareTo(transaction.getTransactionAmount()) < 0) {
                result = new Result("Ошибка: баланс клиента меньше суммы транзакции", ErrorCode.BALANCE_TOO_LOW);
            }
        } else if (transaction.getType() == TransactionTypeCode.DEBIT) {
            if (transaction.getOriginatorAgreement().getBalance().compareTo(transaction.getTransactionAmount()) < 0) {
                result = new Result("Ошибка: баланс клиента меньше суммы транзакции", ErrorCode.BALANCE_TOO_LOW);
            }
        } else {
            result = new Result(" ", ErrorCode.BALANCE_POSITIVE);
        }
    }

    public Result trackBalanceChanges(Transaction transaction, BigDecimal receiverBalance, BigDecimal originatorBalance) {
        if (receiverBalance != transaction.getReceiverAgreement()
                .getBalance() && originatorBalance != transaction
                .getOriginatorAgreement().getBalance()) {
            return new Result("Операция прошла успешно", ErrorCode.OK);
        }
        return new Result("Ошибка", ErrorCode.UNKNOWN_COMMAND);
    }
}
