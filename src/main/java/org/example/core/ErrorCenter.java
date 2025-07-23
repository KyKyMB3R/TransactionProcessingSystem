package org.example.core;


import java.util.ArrayList;
import java.util.List;

public final class ErrorCenter {
    private static final List<Result> log = new ArrayList<>();

    private ErrorCenter() {
    }

    static void record(Result res) {
        log.add(res);
    }

    public static List<Result> all() {
        return List.copyOf(log);
    }

    public static void clear() {
        log.clear();
    }
}
