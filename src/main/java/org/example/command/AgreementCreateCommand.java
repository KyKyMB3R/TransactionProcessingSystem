package org.example.command;

import org.example.core.CommandResult;
import org.example.model.Agreement;
import org.example.model.Client;
import org.example.storage.AgreementStorage;
import org.example.storage.ClientStorage;

public class AgreementCreateCommand implements Command {


    public void validate(String[] args) {
        if (args.length != 2 || !args[0].equals("byClient")) {
            throw new IllegalArgumentException("Ошибка: используйте формат agreement create byClient <id>");
        }
        try {
            int id = Integer.parseInt(args[1]);
            if (ClientStorage.findById(id) == null) {
                throw new IllegalArgumentException("Ошибка: клиент с id " + id + " не найден.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Ошибка: id должен быть числом.");
        }
    }

    public void execute(String[] args) {
        int id = Integer.parseInt(args[1]);
        Client client = ClientStorage.findById(id);
        Agreement agreement = new Agreement(client);
        client.addAgreement(agreement);
        AgreementStorage.save(agreement);
        System.out.println("Создан договор c id = " + agreement.getId() + " для клиента " + client.getFullName());
    }

    @Override
    public CommandResult run(String[] args) {
        return null;
    }
}
