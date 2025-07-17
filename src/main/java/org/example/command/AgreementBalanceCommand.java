package org.example.command;

import org.example.core.CommandResult;
import org.example.core.ErrorCode;
import org.example.manager.AgreementManager;
import org.example.model.Agreement;

import java.math.BigDecimal;

public class AgreementBalanceCommand implements Command {
    @Override
    public CommandResult run(String[] args) {
        if (args.length != 3) {
            return new CommandResult(
                    "Ошибка: нужно ввести ID клиента, decrease/increase/set и <value>.",
                    ErrorCode.ARG_COUNT_MISMATCH);
        }

        try {
            return editBalance(args);
        } catch (NumberFormatException e) {
            return new CommandResult("Ошибка: ID и <value> должны быть числом", ErrorCode.BAD_ARGUMENT);
        }
    }

    private CommandResult editBalance(String... args) {
        Agreement agreement = AgreementManager.tryFindAgreementByClientId(Integer.parseInt(args[0]));
        if (agreement == null) {
            return new CommandResult("Договора с таким ID не существует", ErrorCode.AGREEMENT_NOT_FOUND);
        }
        if (args[1].equals("decrease") && agreement.getBalance().compareTo(new BigDecimal(args[2])) < 0) {
            return new CommandResult("Ошибка: недостаточно средств на счете.", ErrorCode.BALANCE_IS_EMPTY);
        }
        switch (args[1]) {
            case "decrease" -> {
                agreement.setBalance(agreement.getBalance().subtract(new BigDecimal(args[2])));
                return new CommandResult(
                        "С баланс договора ID: " + agreement.getId() + " было снято " + args[2] + ". " +
                                "Текущий баланс: " + agreement.getBalance(),
                        ErrorCode.OK);
            }
            case "increase" -> {
                agreement.setBalance(agreement.getBalance().add(new BigDecimal(args[2])));
                return new CommandResult(
                        "Баланс договора ID: " + agreement.getId() + " пополнен на " + args[2] + ". " +
                                "Текущий баланс: " + agreement.getBalance(),
                        ErrorCode.OK);
            }

            case "set" -> {
                agreement.setBalance(new BigDecimal(args[2]));
                return new CommandResult(
                        "Баланс договора ID: " + agreement.getId() + " был изменен на " + args[2] + ".",
                        ErrorCode.OK);
            }
            default -> {
                return new CommandResult("Неверный аргумент: " + args[1] + " попробуйте decrease/increase/set"
                        , ErrorCode.ARG_COUNT_MISMATCH);
            }
        }
    }
}
