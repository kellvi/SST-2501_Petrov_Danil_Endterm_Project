package bank.factory;

import bank.domain.*;
import bank.exception.BankException;
import bank.strategy.SavingsInterestStrategy;

public class AccountFactory {

    public static Account createAccount(String type, int id) {

        if (type == null) {
            throw new BankException("Тип счета не может быть пустым");
        }

        if (type.equalsIgnoreCase("savings")) {
            return new SavingsAccount(id, new SavingsInterestStrategy());
        }

        if (type.equalsIgnoreCase("checking")) {
            return new CheckingAccount(id);
        }

        throw new BankException("Неверный тип счета");
    }
}
