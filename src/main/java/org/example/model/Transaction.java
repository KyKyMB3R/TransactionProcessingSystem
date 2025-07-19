package org.example.model;

import org.example.core.TransactionCode;

import java.math.BigDecimal;

public class Transaction {
    private final int idOperation;
    private int idLastOperation;
    private final BigDecimal transactionAmount;
    private final TransactionCode direction;
    private final TransactionCode status;
    private final TransactionCode type;
    private final Agreement originatorAgreement;
    private final Agreement receiverAgreement;

    public Transaction(int idOperation, TransactionCode direction, TransactionCode type, Agreement originatorAgreement,
                       Agreement receiverAgreement, BigDecimal transactionAmount) {
        this.idOperation = idOperation;
        this.direction = direction;
        this.type = type;
        this.originatorAgreement = originatorAgreement;
        this.receiverAgreement = receiverAgreement;
        this.transactionAmount = transactionAmount;
        status = TransactionCode.STATUS_NEW;
    }

    public void setIdLastOperation(int idLastOperation) {
        this.idLastOperation = idLastOperation;
    }

    public Agreement getReceiverAgreement() {
        return receiverAgreement;
    }

    public Agreement getOriginatorAgreement() {
        return originatorAgreement;
    }

    public TransactionCode getType() {
        return type;
    }

    public TransactionCode getStatus() {
        return status;
    }

    public TransactionCode getDirection() {
        return direction;
    }

    public BigDecimal getTransactionAmount() {
        return transactionAmount;
    }

    public int getIdLastOperation() {
        return idLastOperation;
    }

    public int getIdOperation() {
        return idOperation;
    }
}
