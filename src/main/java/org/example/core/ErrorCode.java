package org.example.core;


public enum ErrorCode {
    OK(0),
    UNKNOWN_COMMAND(1),
    ARG_COUNT_MISMATCH(2),
    BAD_ARGUMENT(3),
    CLIENT_NOT_FOUND(4);

    private final int code;

    ErrorCode(int code) {
        this.code = code;
    }

    public int get() {
        return code;
    }
}
