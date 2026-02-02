package bank.domain;

import bank.exception.BankException;
import bank.strategy.InterestStrategy;

public class SavingsAccount extends Account {

    private InterestStrategy interestStrategy;

    public SavingsAccount(int id, InterestStrategy interestStrategy) {
        super(id);
        this.interestStrategy = interestStrategy;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new BankException("Сумма снятия должна быть больше нуля");
        }
        if (amount > getBalance()) {
            throw new BankException("Недостаточно денег");
        }
        setBalance(getBalance() - amount);
        addTransaction(new Transaction(amount, TransactionType.WITHDRAW));
    }

    @Override
    public void applyInterest() {
        double interest = interestStrategy.calculate(getBalance());
        setBalance(getBalance() + interest);
    }
}
