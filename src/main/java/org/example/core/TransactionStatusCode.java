package org.example.core;

public enum TransactionStatusCode {
    NEW(0),
    FINISHED(1),
    REJECTED(2);

    private final int code;

    TransactionStatusCode(int code) {
        this.code = code;
    }

    public int get() {
        return code;
    }
}
