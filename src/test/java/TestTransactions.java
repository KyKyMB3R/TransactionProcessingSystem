import org.example.command.*;
import org.example.core.ErrorCode;
import org.example.core.TransactionDirectionCode;
import org.example.core.TransactionTypeCode;
import org.example.manager.AgreementManager;
import org.example.manager.ClientManager;
import org.example.manager.TransactionManager;
import org.example.manager.TransactionWorkflowManager;
import org.example.model.Agreement;
import org.example.transactions.AdjustmentTransactionProcessor;
import org.example.transactions.OriginalTransactionProcessor;
import org.example.transactions.ProcessingManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestTransactions {
    private static CommandRegistry registry;
    private ClientManager info;
    String name1 = "Попугай";
    String lastName1 = "Голеньев";
    String patronymic1 = "Валентинов";
    Command commandClientRegister;
    Command commandBalance;
    Command commandAgreementRegister;
    ProcessingManager process = new ProcessingManager();
    TransactionManager transactionManager = new TransactionManager();
    TransactionWorkflowManager transactionWorkflowManager = new TransactionWorkflowManager();

    @BeforeEach
    void setUp() {
        registry = new CommandRegistry();
        AgreementManager.clear();
        ClientManager.clear();
        TransactionManager.clear();
        registry.register("client create", new ClientCreateCommand());
        commandClientRegister = registry.get("client create");
        registry.register("agreement create", new AgreementCreateCommand());
        commandAgreementRegister = registry.get("agreement create");
        registry.register("agreement balance", new AgreementBalanceCommand());
        commandBalance = registry.get("agreement balance");
        commandClientRegister.run(new String[]{name1, lastName1, patronymic1});
        commandAgreementRegister.run(new String[]{"1"});
        commandClientRegister.run(new String[]{"Andrey", "Petrov", "Petrovich"});
        commandAgreementRegister.run(new String[]{"2"});
    }

    @Test
    void TestProcessingOriginalTransactionDebit() {
        commandBalance.run(new String[]{"1", "set", "500"});
        assertEquals(new BigDecimal(500), AgreementManager.findAgreementById(1).getBalance());
        Agreement agreement1 = AgreementManager.findAgreementById(1);
        Agreement agreement2 = AgreementManager.findAgreementById(2);
        transactionManager.createTransaction(TransactionDirectionCode.ORIGINAL,
                TransactionTypeCode.DEBIT, agreement1, agreement2, new BigDecimal(400));
        process.processingTransactions(1);
        assertEquals(new BigDecimal(400), AgreementManager.findAgreementById(2).getBalance());
        assertEquals(new BigDecimal(100), AgreementManager.findAgreementById(1).getBalance());
    }

    @Test
    void TestProcessingOriginalTransactionCredit() {
        commandBalance.run(new String[]{"2", "set", "500"});
        assertEquals(new BigDecimal(500), AgreementManager.findAgreementById(2).getBalance());
        Agreement agreement1 = AgreementManager.findAgreementById(1);
        Agreement agreement2 = AgreementManager.findAgreementById(2);
        transactionManager.createTransaction(TransactionDirectionCode.ORIGINAL,
                TransactionTypeCode.CREDIT, agreement1, agreement2, new BigDecimal(400));
        process.processingTransactions(1);
        assertEquals(new BigDecimal(400), AgreementManager.findAgreementById(1).getBalance());
        assertEquals(new BigDecimal(100), AgreementManager.findAgreementById(2).getBalance());
    }

    @Test
    void TestProcessingOriginalTransactionTRANSACTION_NOT_FOUND() {
        assertEquals(ErrorCode.TRANSACTION_NOT_FOUND, process.processingTransactions(1).getCode());
    }

    @Test
    void TestProcessingOriginalTransactionCreditBALANCE_TOLOW() {
        Agreement agreement1 = AgreementManager.findAgreementById(1);
        Agreement agreement2 = AgreementManager.findAgreementById(2);
        commandBalance.run(new String[]{"2", "set", "100"});
        assertEquals(new BigDecimal(100), AgreementManager.findAgreementById(2).getBalance());
        transactionManager.createTransaction(TransactionDirectionCode.ORIGINAL,
                TransactionTypeCode.CREDIT, agreement1, agreement2, new BigDecimal(400));
        assertEquals(ErrorCode.BALANCE_TOO_LOW, process.processingTransactions(1).getCode());
    }

    @Test
    void TestProcessingOriginalTransactionDebitBALANCE_TOLOW() {
        Agreement agreement1 = AgreementManager.findAgreementById(1);
        Agreement agreement2 = AgreementManager.findAgreementById(2);
        commandBalance.run(new String[]{"1", "set", "100"});
        assertEquals(new BigDecimal(100), AgreementManager.findAgreementById(1).getBalance());
        transactionManager.createTransaction(TransactionDirectionCode.ORIGINAL,
                TransactionTypeCode.DEBIT, agreement1, agreement2, new BigDecimal(400));
        assertEquals(ErrorCode.BALANCE_TOO_LOW, process.processingTransactions(1).getCode());
    }

    @Test
    void TestProcessingAdjustmentTransactionDebit() {
        Agreement agreement1 = AgreementManager.findAgreementById(1);
        Agreement agreement2 = AgreementManager.findAgreementById(2);
        commandBalance.run(new String[]{"1", "set", "500"});
        assertEquals(new BigDecimal(500), AgreementManager.findAgreementById(1).getBalance());
        transactionManager.createTransaction(TransactionDirectionCode.ORIGINAL,
                TransactionTypeCode.DEBIT, agreement1, agreement2, new BigDecimal(400));
        process.processingTransactions(1);
        transactionManager.createTransaction(1,TransactionDirectionCode.ADJUSTMENT, new BigDecimal(100));
        process.processingTransactions(2);
        assertEquals(new BigDecimal(300), AgreementManager.findAgreementById(2).getBalance());
        assertEquals(new BigDecimal(200), AgreementManager.findAgreementById(1).getBalance());
    }

    @Test
    void TestProcessingAdjustmentTransactionCredit() {
        Agreement agreement1 = AgreementManager.findAgreementById(1);
        Agreement agreement2 = AgreementManager.findAgreementById(2);
        commandBalance.run(new String[]{"2", "set", "500"});
        assertEquals(new BigDecimal(500), AgreementManager.findAgreementById(2).getBalance());
        transactionManager.createTransaction(TransactionDirectionCode.ORIGINAL,
                TransactionTypeCode.CREDIT, agreement1, agreement2, new BigDecimal(400));
        process.processingTransactions(1);
        transactionManager.createTransaction(1, TransactionDirectionCode.ADJUSTMENT, new BigDecimal(100));
        process.processingTransactions(2);
        assertEquals(new BigDecimal(300), AgreementManager.findAgreementById(1).getBalance());
        assertEquals(new BigDecimal(200), AgreementManager.findAgreementById(2).getBalance());
    }

    @Test
    void TestProcessingAdjustmentTransactionTRANSACTION_NOT_FOUND() {
        assertEquals(ErrorCode.TRANSACTION_NOT_FOUND, process.processingTransactions(1).getCode());
    }

    @Test
    void TestProcessingAdjustmentTransactionCreditBALANCE_TOLOW() {
        Agreement agreement1 = AgreementManager.findAgreementById(1);
        Agreement agreement2 = AgreementManager.findAgreementById(2);
        commandBalance.run(new String[]{"2", "set", "100"});
        assertEquals(new BigDecimal(100), AgreementManager.findAgreementById(2).getBalance());
        transactionManager.createTransaction(TransactionDirectionCode.ORIGINAL,
                TransactionTypeCode.CREDIT, agreement1, agreement2, new BigDecimal(100));
        process.processingTransactions(1);
        transactionManager.createTransaction(1, TransactionDirectionCode.ADJUSTMENT, new BigDecimal(200));
        assertEquals(ErrorCode.BALANCE_TOO_LOW, process.processingTransactions(2).getCode());
    }

    @Test
    void TestProcessingAdjustmentTransactionDebitBALANCE_TOLOW() {
        Agreement agreement1 = AgreementManager.findAgreementById(1);
        Agreement agreement2 = AgreementManager.findAgreementById(2);
        commandBalance.run(new String[]{"1", "set", "400"});
        assertEquals(new BigDecimal(400), AgreementManager.findAgreementById(1).getBalance());
        transactionManager.createTransaction(TransactionDirectionCode.ORIGINAL,
                TransactionTypeCode.DEBIT, agreement1, agreement2, new BigDecimal(400));
        process.processingTransactions(1);
        transactionManager.createTransaction(1, TransactionDirectionCode.ADJUSTMENT, new BigDecimal(500));
        assertEquals(ErrorCode.BALANCE_TOO_LOW, process.processingTransactions(2).getCode());
    }


    @Test
    void TESTER() {
        commandBalance.run(new String[]{"1", "set", "500"});
        assertEquals(new BigDecimal(500), AgreementManager.findAgreementById(1).getBalance());
        Agreement agreement1 = AgreementManager.findAgreementById(1);
        Agreement agreement2 = AgreementManager.findAgreementById(2);
        transactionManager.createTransaction(TransactionDirectionCode.ORIGINAL,
                TransactionTypeCode.DEBIT, agreement1, agreement2, new BigDecimal(400));
        transactionManager.createTransaction(TransactionDirectionCode.ORIGINAL,
                TransactionTypeCode.DEBIT, agreement1, agreement2, new BigDecimal(400));
        transactionManager.createTransaction(TransactionDirectionCode.ORIGINAL,
                TransactionTypeCode.DEBIT, agreement1, agreement2, new BigDecimal(400));
        transactionManager.createTransaction(TransactionDirectionCode.ORIGINAL,
                TransactionTypeCode.DEBIT, agreement1, agreement2, new BigDecimal(400));
        transactionManager.createTransaction(1, TransactionDirectionCode.ADJUSTMENT, new BigDecimal(1));
        transactionManager.createTransaction(2, TransactionDirectionCode.ADJUSTMENT, new BigDecimal(1));
        transactionManager.createTransaction(3, TransactionDirectionCode.ADJUSTMENT, new BigDecimal(1));
        transactionManager.createTransaction(4, TransactionDirectionCode.ADJUSTMENT, new BigDecimal(1));

    }
}
