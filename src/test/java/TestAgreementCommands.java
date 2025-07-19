import org.example.command.*;
import org.example.core.CommandResult;
import org.example.core.ErrorCode;
import org.example.manager.AgreementManager;
import org.example.manager.ClientManager;
import org.example.model.Agreement;
import org.example.model.Client;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestAgreementCommands {
    private static CommandRegistry registry;
    private ClientManager info;
    String name1 = "Попугай";
    String lastName1 = "Голеньев";
    String patronymic1 = "Валентинов";
    Command commandClientRegister;
    Command commandBalance;
    Command commandAgreementRegister;
    Command commandAgreementList;

    @BeforeEach
    void setUp() {
        registry = new CommandRegistry();
        AgreementManager.clear();
        ClientManager.clear();
        registry.register("client create", new ClientCreateCommand());
        commandClientRegister = registry.get("client create");
        registry.register("agreement create", new AgreementCreateCommand());
        commandAgreementRegister = registry.get("agreement create");
        registry.register("agreement balance", new AgreementBalanceCommand());
        commandBalance = registry.get("agreement balance");
        registry.register("agreement list", new AgreementListCommand());
        commandAgreementList = registry.get("agreement list");

    }

    @Test
    void TestAgreementCreateCommandOK() {
        commandClientRegister.run(new String[]{name1, lastName1, patronymic1});
        assertEquals(ErrorCode.OK, commandAgreementRegister.run(new String[]{"1"}).getCode());
    }

    @Test
    void TestAgreementCreateCommandOKClientHasAgreement() {
        commandClientRegister.run(new String[]{name1, lastName1, patronymic1});
        commandAgreementRegister.run(new String[]{"1"});
        assertEquals(ErrorCode.HAS_AGREEMENT, commandAgreementRegister.run(new String[]{"1"}).getCode());
        assertTrue(commandAgreementRegister.run(new String[]{"1"}).getMessage().equals(
                "Ошибка: у клиента ID: 1 уже есть договор ID: 1"));

    }

    @Test
    void TestAgreementCreateCommandARG_COUNT_MISMATCH() {
        commandClientRegister.run(new String[]{name1, lastName1, patronymic1});
        assertEquals(ErrorCode.ARG_COUNT_MISMATCH, commandAgreementRegister.run(
                new String[]{"1", name1, lastName1, patronymic1}).getCode());
    }

    @Test
    void TestAgreementCreateCommandBAD_ARGUMENT() {
        commandClientRegister.run(new String[]{name1, lastName1, patronymic1});
        assertEquals(ErrorCode.BAD_ARGUMENT, commandAgreementRegister.run(new String[]{name1}).getCode());
    }

    @Test
    void TestAgreementListARG_COUNT_MISMATCH() {
        assertEquals(ErrorCode.ARG_COUNT_MISMATCH, commandAgreementList.run(new String[]{"1"}).getCode());
    }

    @Test
    void TestAgreementListOKisEmpty() {
        assertTrue(commandAgreementList.run(new String[]{}).getMessage().equals("Список договоров пуст"));
        assertEquals(ErrorCode.OK, commandAgreementList.run(new String[]{}).getCode());
    }

    @Test
    void TestAgreementListOK() {
        commandClientRegister.run(new String[]{name1, lastName1, patronymic1});
        commandClientRegister.run(new String[]{"Анатолий", "Петров", "Петрович"});
        commandClientRegister.run(new String[]{"Стасян", "Головкин"});
        commandClientRegister.run(new String[]{"Петр", "Романов", "Лабубович"});
        commandAgreementRegister.run(new String[]{"1"});
        commandAgreementRegister.run(new String[]{"2"});
        commandAgreementRegister.run(new String[]{"3"});
        commandAgreementRegister.run(new String[]{"4"});
        assertEquals(ErrorCode.OK, commandAgreementList.run(new String[]{}).getCode());
        assertTrue(commandAgreementList.run(new String[]{}).getMessage().equals(
                "Список договоров:\n" +
                        "ID: 1, Договор клиента ID: 1. Баланс: 0\n" +
                        "ID: 2, Договор клиента ID: 2. Баланс: 0\n" +
                        "ID: 3, Договор клиента ID: 3. Баланс: 0\n" +
                        "ID: 4, Договор клиента ID: 4. Баланс: 0"
        ));
    }

    @Test
    void AgreementBalanceIncrease() {
        commandClientRegister.run(new String[]{name1, lastName1, patronymic1});
        commandAgreementRegister.run(new String[]{"1"});
        assertEquals(ErrorCode.OK, commandBalance.run(new String[]{"1", "increase", "100"}).getCode());
        assertTrue(commandBalance.run(new String[]{"1", "increase", "100"}).getMessage().equalsIgnoreCase(
                "Баланс договора ID: 1 пополнен на 100. Текущий баланс: 200"
        ));
    }

    @Test
    void AgreementBalanceDecrease() {
        commandClientRegister.run(new String[]{name1, lastName1, patronymic1});
        commandAgreementRegister.run(new String[]{"1"});
        commandBalance.run(new String[]{"1", "set", "1000"});
        assertEquals(ErrorCode.OK, commandBalance.run(new String[]{"1", "decrease", "100"}).getCode());
        assertTrue(commandBalance.run(new String[]{"1", "decrease", "100"}).getMessage().equalsIgnoreCase(
                "С баланс договора ID: 1 было снято 100. Текущий баланс: 800"
        ));
    }

    @Test
    void AgreementBalanceSet() {
        commandClientRegister.run(new String[]{name1, lastName1, patronymic1});
        commandAgreementRegister.run(new String[]{"1"});
        assertEquals(ErrorCode.OK, commandBalance.run(new String[]{"1", "set", "100"}).getCode());
        assertTrue(commandBalance.run(new String[]{"1", "set", "100"}).getMessage().equalsIgnoreCase(
                "Баланс договора ID: 1 был изменен на 100."
        ));
    }

    @Test
    void AgreementBalanceARG_COUNT_MISMATCH() {
        assertEquals(ErrorCode.ARG_COUNT_MISMATCH, commandBalance.run(new String[]{"2", "100"}).getCode());
    }

    @Test
    void AgreementBalanceBAD_ARGUMENT() {
        assertEquals(ErrorCode.BAD_ARGUMENT, commandBalance.run(new String[]{"set", "set", "set"}).getCode());
    }

    @Test
    void AgreementBalanceAGREEMENT_NOT_FOUND() {
        assertEquals(ErrorCode.AGREEMENT_NOT_FOUND, commandBalance.run(new String[]{"5", "set", "500"}).getCode());
    }

    @Test
    void AgreementBalanceBALANCE_IS_EMPTY() {
        commandClientRegister.run(new String[]{name1, lastName1, patronymic1});
        commandAgreementRegister.run(new String[]{"1"});
        commandBalance.run(new String[]{"1", "set", "400"});
        assertEquals(ErrorCode.BALANCE_IS_EMPTY, commandBalance.run(new String[]{"1", "decrease", "500"}).getCode());
    }

    @Test
    void AgreementBalanceARG_COUNT_MISMATCHArgument() {
        commandClientRegister.run(new String[]{name1, lastName1, patronymic1});
        commandAgreementRegister.run(new String[]{"1"});
        assertEquals(ErrorCode.ARG_COUNT_MISMATCH, commandBalance.run(new String[]{"1", "sat", "500"}).getCode());
    }

}

