package org.example.core;


public class CommandResult {
    private final String message;
    private final ErrorCode code;

    public CommandResult(String message, ErrorCode code) {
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
