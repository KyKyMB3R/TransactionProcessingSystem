package org.example.command;

import org.example.core.CommandResult;
import org.example.core.ErrorCode;
import org.example.model.Client;
import org.example.storage.ClientStorage;

import java.util.ArrayList;

public class ClientEditCommand implements Command {

    @Override
    public CommandResult run(String[] args) {
        if (args.length <= 2 || args.length > 3) {
            return new CommandResult("Ошибка: Введите ID, имя и фамилию",
                    ErrorCode.ARG_COUNT_MISMATCH);
        }
        try {
            int id = Integer.parseInt(args[0]);
            ArrayList<String> editedArgs = new ArrayList<>();
            editedArgs.add(String.valueOf(args[1]));
            editedArgs.add(String.valueOf(args[2]));
            Client client = ClientStorage.findById(id);
            if (client == null) {
                return new CommandResult("Ошибка: клиент с ID " + id + " не найден",
                        ErrorCode.CLIENT_NOT_FOUND);
            }
            ClientStorage.edit(id, editedArgs);

            return new CommandResult(
                    "Имя и фамилия клиента " + id + "изменены на " + editedArgs.get(0) + " " + editedArgs.get(1),
                    ErrorCode.OK
            );
        } catch (NumberFormatException e) {
            return new CommandResult("Ошибка: ID должно быть числом", ErrorCode.BAD_ARGUMENT);
        }
    }
}
