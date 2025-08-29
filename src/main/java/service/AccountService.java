package service;

import model.Account;
import model.Machine;
import repository.AccountRepository;

import java.util.List;

public class AccountService {
    private final AccountRepository accountRepository = new AccountRepository();

    public boolean checkLogin(String username, String password) {
        Account account = accountRepository.findByUsername(username);
        return account != null && account.getPassword().equals(password);
    }

    public boolean addAccount(Account account) {
        if (account == null) return false;
        accountRepository.add(account);
        return true;
    }

    public boolean updateAccount(Long id, Account account) {
        if (accountRepository.findOne(id) == null) return false;
        accountRepository.update(id, account);
        return true;
    }

    public boolean deleteAccount(Long id) {
        if (accountRepository.findOne(id) == null) return false;
        accountRepository.delete(id);
        return true;
    }

    public List<Account> getAllAccount() {
        return accountRepository.getAll();
    }

    public Account findOneAccount(Long id) {
        return accountRepository.findOne(id);
    }

    public Account findByUsername(String username) {
        return accountRepository.findByUsername(username);
    }
}

