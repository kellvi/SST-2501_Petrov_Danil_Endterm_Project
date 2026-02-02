package bank.domain;

import java.time.LocalDateTime;

public class Transaction {
    private double amount;
    private TransactionType type;
    private LocalDateTime date;

    public Transaction(double amount, TransactionType type) {
        this.amount = amount;
        this.type = type;
        this.date = LocalDateTime.now();
    }

    public double getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public LocalDateTime getDate() {
        return date;
    }
}
