package bank.service;

import bank.domain.Account;
import bank.repository.AccountRepository;

public class AccountService {

    private AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void deposit(int accountId, double amount) {
        Account account = accountRepository.findById(accountId);
        account.deposit(amount);
    }

    public void withdraw(int accountId, double amount) {
        Account account = accountRepository.findById(accountId);
        account.withdraw(amount);
    }

    public void applyInterest(int accountId) {
        Account account = accountRepository.findById(accountId);
        account.applyInterest();
    }

    public double getBalance(int accountId) {
        return accountRepository.findById(accountId).getBalance();
    }
}
