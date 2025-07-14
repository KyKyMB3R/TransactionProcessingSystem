package org.example.command;

import org.example.core.CommandResult;
import org.example.core.ErrorCode;
import org.example.manager.ClientManager;
import org.example.model.Client;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ClientListCommand implements Command {
    @Override
    public CommandResult run(String[] args) {
        if (args.length != 0) {
            return new CommandResult("Ошибка: команда client list не принимает аргументы", ErrorCode.ARG_COUNT_MISMATCH);
        }

        List<Client> clients = ClientManager.getAll();
        if (clients.isEmpty()) {
            return new CommandResult("Список клиентов пуст", ErrorCode.OK);
        }

        String result = clients.stream()
                .sorted(Comparator.comparingInt(Client::getId))
                .map(client -> "ID: " + client.getId() + ", " + client.getFullName())
                .collect(Collectors.joining("\n"));

        return new CommandResult(result, ErrorCode.OK);
    }
}
