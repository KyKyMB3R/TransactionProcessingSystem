package org.example.core;

public enum TransactionTypeCode {
    TYPE_CREDIT(1),
    TYPE_DEBIT(2);

    private final int code;

    TransactionTypeCode(int code) {
        this.code = code;
    }

    public int get() {
        return code;
    }

}
