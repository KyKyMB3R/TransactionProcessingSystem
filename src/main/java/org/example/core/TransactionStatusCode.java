package org.example.core;

public enum TransactionStatusCode {
    STATUS_NEW(0),
    STATUS_FINISHED(1),
    STATUS_REJECTED(2);

    private final int code;

    TransactionStatusCode(int code) {
        this.code = code;
    }

    public int get() {
        return code;
    }
}
