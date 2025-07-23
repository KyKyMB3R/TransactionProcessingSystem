package org.example.core;


public class Result {
    private final String message;
    private final ErrorCode code;

    public Result(String message, ErrorCode code) {
        this.message = message;
        this.code = code;
        ErrorCenter.record(this);
    }

    public String getMessage() {
        return message;
    }

    public ErrorCode getCode() {
        return code;
    }

    public boolean isOk() {
        return code == ErrorCode.OK;
    }

    @Override
    public String toString() {
        return message;
    }
}
