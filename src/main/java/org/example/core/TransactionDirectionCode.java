package org.example.core;

public enum TransactionDirectionCode {
    ORIGINAL(1),
    REVERSE(2),
    ADJUSTMENT(3),
    INCREMENT(4);


    private final int code;

    TransactionDirectionCode(int code) {
        this.code = code;
    }

    public int get() {
        return code;
    }
}
