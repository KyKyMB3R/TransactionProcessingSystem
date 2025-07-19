package org.example.core;

public enum TransactionCode {
    STATUS_NEW(0),
    STATUS_FINISHED(1),
    STATUS_REJECTED(2),
    DIRECTION_ORIGINAL(3),
    DIRECTION_REVERSE(4),
    DIRECTION_ADJUSTMENT(5),
    DIRECTION_INCREMENT(6),
    TYPE_CREDIT(7),
    TYPE_DEBIT(8);


    private final int code;

    TransactionCode(int code) {
        this.code = code;
    }

    public int get() {
        return code;
    }
}
