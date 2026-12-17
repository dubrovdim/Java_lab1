package ua.kpi.comsys.dop;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionProcessorTest {
    private final TransactionProcessor processor = new TransactionProcessor();

    @Test
    void formatsDeposit() {
        var transaction = new Deposit("ACC-101", new BigDecimal("150.25"));

        assertEquals("Transaction Type: DEPOSIT\nAccount: ACC-101\nAmount: USD 150.25",
                processor.process(transaction));
    }

    @Test
    void formatsWithdrawal() {
        var transaction = new Withdrawal("ACC-202", new BigDecimal("50.00"), "Groceries");

        assertEquals("Transaction Type: WITHDRAWAL\nAccount: ACC-202\nCategory: Groceries\nAmount: USD 50.00",
                processor.process(transaction));
    }

    @Test
    void formatsTransfer() {
        var transaction = new Transfer("ACC-101", "ACC-202", new BigDecimal("0.01"));

        assertEquals("Transaction Type: TRANSFER\nFrom: ACC-101\nTo: ACC-202\nAmount: USD 0.01",
                processor.process(transaction));
    }

    @Test
    void rejectsNullTransactionWithRequiredMessage() {
        var exception = assertThrows(IllegalArgumentException.class, () -> processor.process(null));

        assertEquals("Transaction cannot be null", exception.getMessage());
    }
}
