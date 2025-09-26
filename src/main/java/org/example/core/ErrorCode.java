package org.example.core;


public enum ErrorCode {
    OK(0),
    UNKNOWN_COMMAND(1),
    ARG_COUNT_MISMATCH(2),
    BAD_ARGUMENT(3),
    CLIENT_NOT_FOUND(4),
    AGREEMENT_NOT_FOUND(5),
    BALANCE_IS_EMPTY(6),
    HAS_AGREEMENT(7),
    TRANSACTION_NOT_FOUND(8),
    BALANCE_TOO_LOW(9),
    BALANCE_POSITIVE(10);

    private final int code;

    ErrorCode(int code) {
        this.code = code;
    }

    public int get() {
        return code;
    }
}
