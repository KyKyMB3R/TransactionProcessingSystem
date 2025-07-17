package org.example.command;

import org.example.core.CommandResult;
import org.example.core.ErrorCode;
import org.example.manager.AgreementManager;
import org.example.model.Agreement;


public class AgreementCreateCommand implements Command {
    @Override
    public CommandResult run(String[] args) {
        if (args.length != 1) {
            return new CommandResult(
                    "Ошибка: нужно ввести ID клиента.",
                    ErrorCode.ARG_COUNT_MISMATCH);
        }

        try {
            Agreement agreement = AgreementManager.createAgreement(Integer.parseInt(args[0]));
            return new CommandResult(
                    "Создан договор с ID: " + agreement.getId() + " для клиента с ID: " + args[0],
                    ErrorCode.OK);

        } catch (NumberFormatException e) {
            return new CommandResult("Ошибка: ID должен быть числом", ErrorCode.BAD_ARGUMENT);
        }


    }
}
