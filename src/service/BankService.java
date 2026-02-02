package bank.service;

import bank.domain.*;
import bank.factory.AccountFactory;
import bank.repository.*;

public class BankService {

    private ClientRepository clientRepository;
    private AccountRepository accountRepository;

    public BankService(ClientRepository clientRepository, AccountRepository accountRepository) {
        this.clientRepository = clientRepository;
        this.accountRepository = accountRepository;
    }

    public void createClient(Client client) {
        clientRepository.add(client);
    }

    public Account openAccount(Client client, String type, int accountId) {
        Account account = AccountFactory.createAccount(type, accountId);
        client.addAccount(account);
        accountRepository.add(account);
        return account;
    }
}
