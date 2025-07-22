package org.example.command;

import org.example.core.Result;
import org.example.core.ErrorCode;
import org.example.manager.AgreementManager;
import org.example.model.Agreement;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AgreementListCommand implements Command {
    @Override
    public Result run(String[] args) {
        if (args.length != 0) {
            return new Result(
                    "Ошибка: команда 'agreement list' не принимает аргументы.",
                    ErrorCode.ARG_COUNT_MISMATCH);
        }

        List<Agreement> agreements = AgreementManager.getAll();
        if (agreements.isEmpty()) {
            return new Result("Список договоров пуст", ErrorCode.OK);
        }

        String result = "Список договоров:\n" + agreements.stream()
                .sorted(Comparator.comparingInt(Agreement::getId))
                .map(agreement -> "ID: " + agreement.getId() + ", " + agreement.getAllInfo())
                .collect(Collectors.joining("\n"));

        return new Result(result, ErrorCode.OK);
    }
}
