package ua.kpi.comsys.dop;

import java.math.BigDecimal;

public record Withdrawal(String accountId, BigDecimal amount, String category) implements Transaction {
    public Withdrawal {
        if (accountId == null || accountId.isBlank()) {
            throw new IllegalArgumentException("Account ID cannot be blank");
        }
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category cannot be blank");
        }
    }
}
