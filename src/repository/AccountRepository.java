package bank.repository;

import bank.domain.Account;
import java.util.List;

public interface AccountRepository {
    void add(Account account);
    Account findById(int id);
    List<Account> findAll();
}
