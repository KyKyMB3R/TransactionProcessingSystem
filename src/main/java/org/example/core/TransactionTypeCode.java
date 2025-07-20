package org.example.core;

public enum TransactionTypeCode {
    CREDIT(1),
    DEBIT(2);

    private final int code;

    TransactionTypeCode(int code) {
        this.code = code;
    }

    public int get() {
        return code;
    }

}
