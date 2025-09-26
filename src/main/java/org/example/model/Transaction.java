package org.example.model;

import org.example.core.TransactionDirectionCode;
import org.example.core.TransactionStatusCode;
import org.example.core.TransactionTypeCode;

import java.math.BigDecimal;

public class Transaction {
    private final int operationId;
    private int lastOperationId;
    private final BigDecimal transactionAmount;
    private final TransactionDirectionCode direction;
    private final TransactionStatusCode status;
    private final TransactionTypeCode type;
    private final Agreement originatorAgreement;
    private final Agreement receiverAgreement;

    public Transaction(int idOperation, TransactionDirectionCode direction, TransactionTypeCode type, Agreement originatorAgreement,
                       Agreement receiverAgreement, BigDecimal transactionAmount) {
        this.operationId = idOperation;
        this.direction = direction;
        this.type = type;
        this.originatorAgreement = originatorAgreement;
        this.receiverAgreement = receiverAgreement;
        this.transactionAmount = transactionAmount;
        status = TransactionStatusCode.NEW;
    }

    public Transaction(int idOperation, int lastOperationId, TransactionDirectionCode direction, TransactionTypeCode type, Agreement originatorAgreement,
                       Agreement receiverAgreement, BigDecimal transactionAmount) {
        this.operationId = idOperation;
        this.direction = direction;
        this.type = type;
        this.originatorAgreement = originatorAgreement;
        this.receiverAgreement = receiverAgreement;
        this.transactionAmount = transactionAmount;
        status = TransactionStatusCode.NEW;
        this.lastOperationId = lastOperationId;
    }
    public int getLastOperationId() {
        return lastOperationId;
    }

    public Agreement getReceiverAgreement() {
        return receiverAgreement;
    }

    public Agreement getOriginatorAgreement() {
        return originatorAgreement;
    }

    public TransactionTypeCode getType() {
        return type;
    }

    public TransactionStatusCode getStatus() {
        return status;
    }

    public TransactionDirectionCode getDirection() {
        return direction;
    }

    public BigDecimal getTransactionAmount() {
        return transactionAmount;
    }

    public int getOperationId() {
        return operationId;
    }
}
