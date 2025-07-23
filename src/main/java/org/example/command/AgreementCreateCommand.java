package org.example.command;

import org.example.core.Result;
import org.example.core.ErrorCode;
import org.example.manager.AgreementManager;
import org.example.manager.ClientManager;
import org.example.model.Agreement;
import org.example.model.Client;


public class AgreementCreateCommand implements Command {
    @Override
    public Result run(String[] args) {
        if (args.length != 1) {
            return new Result(
                    "Ошибка: нужно ввести ID клиента.",
                    ErrorCode.ARG_COUNT_MISMATCH);
        }

        try {
            int id = Integer.parseInt(args[0]);
            Client client = ClientManager.findClientByID(id);
            if(client.hasAgreement()) {
                return new Result(
                        "Ошибка: у клиента ID: " + id + " уже есть договор ID: " + AgreementManager.findAgreementByClientID(id),
                        ErrorCode.HAS_AGREEMENT);
            }
            Agreement agreement = AgreementManager.createAgreement(id);
            return new Result(
                    "Создан договор с ID: " + agreement.getId() + " для клиента с ID: " + args[0],
                    ErrorCode.OK);

        } catch (NumberFormatException e) {
            return new Result("Ошибка: ID должен быть числом", ErrorCode.BAD_ARGUMENT);
        }


    }
}
