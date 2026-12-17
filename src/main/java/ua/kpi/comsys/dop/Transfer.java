package ua.kpi.comsys.dop;

import java.math.BigDecimal;

public record Transfer(String fromAccount, String toAccount, BigDecimal amount) implements Transaction {
    public Transfer {
        if (fromAccount == null || fromAccount.isBlank()) {
            throw new IllegalArgumentException("Source account cannot be blank");
        }
        if (toAccount == null || toAccount.isBlank()) {
            throw new IllegalArgumentException("Destination account cannot be blank");
        }
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }
}
