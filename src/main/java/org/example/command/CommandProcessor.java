package org.example.command;

import org.example.core.Result;
import org.example.core.ErrorCode;

public class CommandProcessor {
    private final CommandRegistry registry;

    public CommandProcessor(CommandRegistry registry) {
        this.registry = registry;
    }

    public Result process(String inputLine) {
        String[] parts = inputLine.trim().split("\\s+");
        if (parts.length < 2) {
            Result res = new Result(
                    "Ошибка: недостаточно аргументов",
                    ErrorCode.ARG_COUNT_MISMATCH);
            System.out.println(res.getMessage());
            return res;
        }

        String key = parts[0] + " " + parts[1];
        Command cmd = registry.get(key);

        if (cmd == null) {
            Result res = new Result(
                    "Ошибка: команда не найдена",
                    ErrorCode.UNKNOWN_COMMAND);
            System.out.println(res.getMessage());
            return res;
        }

        String[] args = java.util.Arrays.copyOfRange(parts, 2, parts.length);
        Result res = cmd.run(args);
        System.out.println(res.getMessage());
        return res;
    }
}
