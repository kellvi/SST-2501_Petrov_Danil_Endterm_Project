package bank.domain;

import bank.exception.BankException;

public class CheckingAccount extends Account {

    public CheckingAccount(int id) {
        super(id);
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
    }
}
