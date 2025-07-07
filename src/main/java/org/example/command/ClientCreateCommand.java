package org.example.command;

import org.example.core.CommandResult;
import org.example.core.ErrorCode;
import org.example.model.Client;
import org.example.storage.ClientStorage;

public class ClientCreateCommand implements Command {

    @Override
    public CommandResult run(String[] args) {
        if (args.length != 2 && args.length != 3) {
            return new CommandResult(
                    "Ошибка: нужно ввести имя и фамилию (и, опционально, отчество).",
                    ErrorCode.ARG_COUNT_MISMATCH);
        }

        String firstName = args[0];
        String lastName = args[1];
        String patronymic = args.length == 3 ? args[2] : null;



        Client client = ClientStorage.getManager().create(firstName, lastName, patronymic);

        return new CommandResult(
                "Создан клиент с id = " + client.getId() + ", " + client.getFullName(),
                ErrorCode.OK);
    }
}