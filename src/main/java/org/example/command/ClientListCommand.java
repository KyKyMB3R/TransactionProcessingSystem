package org.example.command;

import org.example.core.Result;
import org.example.core.ErrorCode;
import org.example.manager.ClientManager;
import org.example.model.Client;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ClientListCommand implements Command {
    @Override
    public Result run(String[] args) {
        if (args.length != 0) {
            return new Result("Ошибка: команда client list не принимает аргументы", ErrorCode.ARG_COUNT_MISMATCH);
        }

        List<Client> clients = ClientManager.getAll();
        if (clients.isEmpty()) {
            return new Result("Список клиентов пуст", ErrorCode.OK);
        }

        String result = clients.stream()
                .sorted(Comparator.comparingInt(Client::getId))
                .map(client -> "ID: " + client.getId() + ", " + client.getFullName())
                .collect(Collectors.joining("\n"));

        return new Result(result, ErrorCode.OK);
    }
}
