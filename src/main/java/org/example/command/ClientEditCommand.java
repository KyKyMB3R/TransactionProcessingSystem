package org.example.command;

import org.example.core.CommandResult;
import org.example.core.ErrorCode;
import org.example.manager.ClientManager;
import org.example.model.Client;

import java.util.ArrayList;

public class ClientEditCommand implements Command {
    String first;
    String last;
    String patronymic;
    int id;

    @Override
    public CommandResult run(String[] args) {
        if (args.length < 3 || args.length > 4) {
            return new CommandResult("Ошибка: Введите ID, имя, фамилию (и, возможно, отчество)",
                    ErrorCode.ARG_COUNT_MISMATCH);
        }

        try {
            id = Integer.parseInt(args[0]);

            Client client = ClientManager.findByID(id);
            if (client == null) {
                return new CommandResult("Ошибка: клиент с ID " + id + " не найден",
                        ErrorCode.CLIENT_NOT_FOUND);
            }

            first = args[1];
            last = args[2];
            patronymic = (args.length == 4) ? args[3] : null;

            ClientManager.edit(id, first, last, patronymic);

            String message = "Клиент с ID " + id + " изменён на: " + first + " " + last;
            if (patronymic != null) {
                message += " " + patronymic;
            }

            return new CommandResult(message, ErrorCode.OK);

        } catch (NumberFormatException e) {
            return new CommandResult("Ошибка: ID должно быть числом", ErrorCode.BAD_ARGUMENT);
        }
    }
}
