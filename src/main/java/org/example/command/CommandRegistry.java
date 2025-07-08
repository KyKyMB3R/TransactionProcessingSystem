package org.example.command;

import java.util.HashMap;
import java.util.Map;

public class CommandRegistry {
    private final Map<String, Command> registry = new HashMap<>();

    public void register(String key, Command command) {
        registry.put(key, command);
    }

    public Command get(String key) {
        return registry.get(key);
    }

    public boolean contains(String key) {
        return registry.containsKey(key);
    }

}
