package bank.domain;

import bank.exception.BankException;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    private int id;
    private double balance;
    private List<Transaction> transactions = new ArrayList<>();

    public Account(int id) {
        this.id = id;
        this.balance = 0;
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    protected void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new BankException("Сумма пополнения должна быть больше нуля");
        }
        balance += amount;
        addTransaction(new Transaction(amount, TransactionType.DEPOSIT));
    }

    public abstract void withdraw(double amount);

    public abstract void applyInterest();
}
