package org.example.core;

public enum TransactionDirectionCode {
    DIRECTION_ORIGINAL(1),
    DIRECTION_REVERSE(2),
    DIRECTION_ADJUSTMENT(3),
    DIRECTION_INCREMENT(4);


    private final int code;

    TransactionDirectionCode(int code) {
        this.code = code;
    }

    public int get() {
        return code;
    }
}
