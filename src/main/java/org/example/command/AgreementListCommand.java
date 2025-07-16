package org.example.command;

import org.example.core.CommandResult;
import org.example.core.ErrorCode;
import org.example.manager.AgreementManager;
import org.example.manager.ClientManager;
import org.example.model.Agreement;
import org.example.model.Client;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AgreementListCommand implements Command {
    @Override
    public CommandResult run(String[] args) {
        if (args.length != 0) {
            return new CommandResult(
                    "Ошибка: команда 'agreement list' не принимает аргументы.",
                    ErrorCode.ARG_COUNT_MISMATCH);
        }

        List<Agreement> agreements = AgreementManager.getAll();
        if (agreements.isEmpty()) {
            return new CommandResult("Список договоров пуст", ErrorCode.OK);
        }

        String result = "Список договоров:\n" + agreements.stream()
                .sorted(Comparator.comparingInt(Agreement::getId))
                .map(agreement -> "ID: " + agreement.getId() + ", " + agreement.getAllInfo())
                .collect(Collectors.joining("\n"));

        return new CommandResult(result, ErrorCode.OK);
    }
}
