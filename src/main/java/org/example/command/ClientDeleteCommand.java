package org.example.command;

import org.example.core.CommandResult;
import org.example.core.ErrorCode;
import org.example.manager.ClientManager;
import org.example.model.Client;


public class ClientDeleteCommand implements Command {
    @Override
    public CommandResult run(String[] args) {
        if (args.length != 1) {
            return new CommandResult("Ошибка: укажите ID клиента", ErrorCode.ARG_COUNT_MISMATCH);
        }

        try {
            int id = Integer.parseInt(args[0]);
            Client client = ClientManager.findClientByID(id);
            if (client == null) {
                return new CommandResult("Ошибка: клиент с ID " + id + " не найден", ErrorCode.CLIENT_NOT_FOUND);
            }

            ClientManager.deleteClient(id);
            return new CommandResult("Клиент с ID " + id + " удалён", ErrorCode.OK);

        } catch (NumberFormatException e) {
            return new CommandResult("Ошибка: ID должен быть числом", ErrorCode.BAD_ARGUMENT);
        }
    }
}
