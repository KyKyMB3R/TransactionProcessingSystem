package org.example.command;

import org.example.core.CommandResult;
import org.example.core.ErrorCode;
import org.example.model.Client;
import org.example.storage.ClientStorage;

public class ClientCreateCommand implements Command {

    @Override
    public CommandResult run(String[] args) {
        if (args.length != 2) {
            return new CommandResult(
                    "Ошибка: нужно ввести имя и фамилию.",
                    ErrorCode.ARG_COUNT_MISMATCH);
        }

        Client client = new Client(args[0], args[1]);
        ClientStorage.save(client);
        return new CommandResult(
                "Создан клиент с id = " + client.getId() + ", " + client.getFullName(),
                ErrorCode.OK);
    }
}