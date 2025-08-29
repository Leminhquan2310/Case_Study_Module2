package controller;

import model.Account;
import service.AccountService;

import java.util.List;

public class AccountController {
    private final AccountService accountService = new AccountService();

    public boolean checkLogin(String username, String password) {
        return accountService.checkLogin(username, password);
    }

    public boolean addAccount(Account account) {
        return accountService.addAccount(account);
    }

    public boolean updateAccount(Long id, Account account) {
        return accountService.updateAccount(id, account);
    }

    public boolean deleteAccount(Long id) {
        return accountService.deleteAccount(id);
    }

    public List<Account> getAllAccount() {
        return accountService.getAllAccount();
    }

    public Account findOneAccount(Long id) {
        return accountService.findOneAccount(id);
    }

    public Account findByUsername(String username) {
        return accountService.findByUsername(username);
    }
}
