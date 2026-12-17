package ua.kpi.comsys.dop;

import java.math.BigDecimal;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionValidationTest {
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void rejectsInvalidDepositAccount(String accountId) {
        assertThrows(IllegalArgumentException.class, () -> new Deposit(accountId, BigDecimal.ONE));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void rejectsInvalidWithdrawalAccount(String accountId) {
        assertThrows(IllegalArgumentException.class,
                () -> new Withdrawal(accountId, BigDecimal.ONE, "Groceries"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void rejectsInvalidWithdrawalCategory(String category) {
        assertThrows(IllegalArgumentException.class,
                () -> new Withdrawal("ACC-101", BigDecimal.ONE, category));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void rejectsInvalidTransferSourceAccount(String fromAccount) {
        assertThrows(IllegalArgumentException.class,
                () -> new Transfer(fromAccount, "ACC-202", BigDecimal.ONE));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void rejectsInvalidTransferDestinationAccount(String toAccount) {
        assertThrows(IllegalArgumentException.class,
                () -> new Transfer("ACC-101", toAccount, BigDecimal.ONE));
    }

    @ParameterizedTest
    @MethodSource("invalidAmounts")
    void rejectsInvalidDepositAmount(BigDecimal amount) {
        assertThrows(IllegalArgumentException.class, () -> new Deposit("ACC-101", amount));
    }

    @ParameterizedTest
    @MethodSource("invalidAmounts")
    void rejectsInvalidWithdrawalAmount(BigDecimal amount) {
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("ACC-101", amount, "Groceries"));
    }

    @ParameterizedTest
    @MethodSource("invalidAmounts")
    void rejectsInvalidTransferAmount(BigDecimal amount) {
        assertThrows(IllegalArgumentException.class, () -> new Transfer("ACC-101", "ACC-202", amount));
    }

    private static Stream<BigDecimal> invalidAmounts() {
        return Stream.of(null, BigDecimal.ZERO, new BigDecimal("0.00"), new BigDecimal("-0.01"));
    }
}
