import org.example.command.*;
import org.example.core.CommandResult;
import org.example.core.ErrorCode;
import org.example.manager.ClientManager;
import org.example.model.Client;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestClientCommands {
    private static CommandRegistry registry;
    private ClientManager info;
    String name1 = "Попугай";
    String lastName1 = "Голеньев";
    String patronymic1 = "Валентинов";
    String name2 = "Антон";
    String lastName2 = "Антонов";
    Command commandRegister;
    Command commandDelete;
    Command commandEdit;
    Command commandList;
    Command commandAgreementRegister;

    @BeforeEach
    void setUp() {
        registry = new CommandRegistry();
        ClientManager.clear();
        registry.register("client create", new ClientCreateCommand());
        commandRegister = registry.get("client create");
        registry.register("client delete", new ClientDeleteCommand());
        commandDelete = registry.get("client delete");
        registry.register("client edit", new ClientEditCommand());
        commandEdit = registry.get("client edit");
        registry.register("client list", new ClientListCommand());
        commandList = registry.get("client list");
        registry.register("agreement create", new AgreementCreateCommand());
        commandAgreementRegister = registry.get("agreement create");
    }


    @Test
    void CreateCommandOK() {
        CommandResult result1 = commandRegister.run(new String[]{name1, lastName1, patronymic1});
        CommandResult result2 = commandRegister.run(new String[]{name2, lastName2});

        assertTrue(result1.getMessage().equals("Создан клиент с ID: " + ClientManager.findClientByID(1).getId() + " " +
                ClientManager.findClientByID(1).getFullName()));
        assertEquals(ErrorCode.OK, commandRegister.run(new String[]{name1, lastName1, patronymic1}).getCode());

        assertTrue(result2.getMessage().equals("Создан клиент с ID: " + ClientManager.findClientByID(2).getId() + " " +
                ClientManager.findClientByID(2).getFullName()));
        assertEquals(ErrorCode.OK, commandRegister.run(new String[]{name2, lastName2}).getCode());
    }

    @Test
    void CreateCommandARG_COUNT_MISMATCH() {
        assertEquals(ErrorCode.ARG_COUNT_MISMATCH, commandRegister.run(new String[]{name1, lastName1, patronymic1, "Alla"}).getCode());
        assertEquals(ErrorCode.ARG_COUNT_MISMATCH, commandRegister.run(new String[]{name1}).getCode());
    }

    @Test
    void DeleteClientCommandOK() {
        commandRegister.run(new String[]{name1, lastName1, patronymic1});
        assertEquals(ErrorCode.OK, commandDelete.run(new String[]{"1"}).getCode());
    }

    @Test
    void DeleteClientCommandARG_COUNT_MISMATCH() {
        commandRegister.run(new String[]{name1, lastName1, patronymic1});
        assertEquals(ErrorCode.ARG_COUNT_MISMATCH, commandDelete.run(new String[]{"1", "Petya"}).getCode());
    }

    @Test
    void DeleteClientCommandARG_COUNT_MISMATCHClientHasAgreement() {
        commandRegister.run(new String[]{name1, lastName1, patronymic1});
        commandAgreementRegister.run(new String[] {"1"});
        assertEquals(ErrorCode.ARG_COUNT_MISMATCH, commandDelete.run(new String[]{"1"}).getCode());
        System.out.println(commandDelete.run(new String[]{"1"}).getMessage());
        assertTrue(commandDelete.run(new String[]{"1"}).getMessage().equals(
                "Ошибка: у банка с клиентом ID: 1 подписан договор ID: 1 Удаление отклонено"));
    }

    @Test
    void DeleteClientCommandCLIENT_NOT_FOUND() {
        assertEquals(ErrorCode.CLIENT_NOT_FOUND, commandDelete.run(new String[]{"1"}).getCode());
        assertEquals(ErrorCode.CLIENT_NOT_FOUND, commandDelete.run(new String[]{"0"}).getCode());
        assertEquals(ErrorCode.CLIENT_NOT_FOUND, commandDelete.run(new String[]{"2"}).getCode());
        assertEquals(ErrorCode.CLIENT_NOT_FOUND, commandDelete.run(new String[]{"3"}).getCode());
        assertEquals(ErrorCode.CLIENT_NOT_FOUND, commandDelete.run(new String[]{"4"}).getCode());
    }

    @Test
    void DeleteClientCommandBAD_ARGUMENT() {
        assertEquals(ErrorCode.BAD_ARGUMENT, commandDelete.run(new String[]{"Petya"}).getCode());
        assertEquals(ErrorCode.BAD_ARGUMENT, commandDelete.run(new String[]{"Олег"}).getCode());
        assertEquals(ErrorCode.BAD_ARGUMENT, commandDelete.run(new String[]{"Вася"}).getCode());
        assertEquals(ErrorCode.BAD_ARGUMENT, commandDelete.run(new String[]{"Саня Петров"}).getCode());
        assertEquals(ErrorCode.BAD_ARGUMENT, commandDelete.run(new String[]{"Mia lao bao"}).getCode());
    }

    @Test
    void EditCommandOK() {
        commandRegister.run(new String[]{name1, lastName1, patronymic1});

        assertTrue(commandEdit.run(new String[]{"1", "Иван", "Иванов"}).getMessage().equals("Клиент с ID 1 изменён на: Иван Иванов"));
        assertEquals(ErrorCode.OK, commandEdit.run(new String[]{"1", "Иван", "Иванов"}).getCode());
    }

    @Test
    void EditCommandARG_COUNT_MISMATCH() {
        commandRegister.run(new String[]{name1, lastName1, patronymic1});
        assertEquals(ErrorCode.ARG_COUNT_MISMATCH, commandEdit.run(new String[]{"Олег"}).getCode());
    }

    @Test
    void EditCommandCLIENT_NOT_FOUND() {
        assertEquals(ErrorCode.CLIENT_NOT_FOUND, commandEdit.run(new String[]{"1", "Вася", "Пупкин"}).getCode());
    }

    @Test
    void EditCommandBAD_ARGUMENT() {
        assertEquals(ErrorCode.BAD_ARGUMENT, commandEdit.run(new String[]{"Олег", "Олегов", "Олежка"}).getCode());
    }

    @Test
    void ListCommandOK() {
        commandRegister.run(new String[]{"Анатолий", "Петров", "Петрович"});
        commandRegister.run(new String[]{"Стасян", "Головкин"});
        commandRegister.run(new String[]{"Петр", "Романов", "Лабубович"});
        commandRegister.run(new String[]{"Лабуба", "Романов"});
        commandRegister.run(new String[]{"Io", "Mio", "Lao"});
        commandRegister.run(new String[]{"Биба", "Герасимов"});
        commandRegister.run(new String[]{"Боба", "Герасимов"});

        assertTrue(commandList.run(new String[]{}).getMessage().equals(
                "ID: 1, Анатолий Петров Петрович\n" +
                        "ID: 2, Стасян Головкин\n" +
                        "ID: 3, Петр Романов Лабубович\n" +
                        "ID: 4, Лабуба Романов\n" +
                        "ID: 5, Io Mio Lao\n" +
                        "ID: 6, Биба Герасимов\n" +
                        "ID: 7, Боба Герасимов"));
        assertEquals(ErrorCode.OK, commandList.run(new String[]{}).getCode());
    }

    @Test
    void ListCommandOKisEmpty() {
        assertEquals(ErrorCode.OK, commandList.run(new String[]{}).getCode());
        assertTrue(commandList.run(new String[]{}).getMessage().equals("Список клиентов пуст"));
    }

    @Test
    void ListCommandBAD_ARGUMENT() {
        assertEquals(ErrorCode.ARG_COUNT_MISMATCH, commandList.run(new String[]{"info"}).getCode());
    }

    @Test
    void RegCommand() {
        assertTrue(registry.contains("client create"));
        assertTrue(registry.contains("client list"));
        assertTrue(registry.contains("client edit"));
        assertTrue(registry.contains("client delete"));
    }

}
