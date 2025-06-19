package org.example.core;


import java.util.ArrayList;
import java.util.List;

public final class ErrorCenter {
    private static final List<CommandResult> log = new ArrayList<>();

    private ErrorCenter() {
    }

    static void record(CommandResult res) {
        log.add(res);
    }

    public static List<CommandResult> all() {
        return List.copyOf(log);
    }

    public static void clear() {
        log.clear();
    }
}
