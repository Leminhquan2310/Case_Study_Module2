package management;

import dto.DatabaseManager;
import model.Account;
import model.Service;

import java.util.List;

public class AccountManagement extends DatabaseManager<Account> {
    private List<Account> listAccounts;

    public AccountManagement() {
        super("src/database/accounts.csv");
        listAccounts = readFile();
    }

    public boolean checkLogin(String username, String password) {
        Account account = findByUsername(username);
        if (account != null) {
            // check password & return
            return account.getPassword().equals(password);
        } else {
            return false;
        }
    }

    public Account findByUsername(String username) {
        for (Account a : listAccounts) {
            if (a.getUsername().equals(username)) return a;
        }
        return null;
    }

    @Override
    public Account getDataFromLine(String line) {
        String[] doc = line.split(",");
        Long id = Long.valueOf(doc[0]);
        return new Account(id, doc[1], doc[2]);
    }

    @Override
    public String getStringFromData(Account a) {
        return a.getId() + "," + a.getUsername() + "," + a.getPassword();
    }

    @Override
    public boolean add(Account account) {
        listAccounts.add(account);
        writeFile(listAccounts);
        return true;
    }

    @Override
    public boolean update(Long id, Account account) {
        int index = findIndexById(id);
        listAccounts.set(index, account);
        writeFile(listAccounts);
        return true;
    }

    @Override
    public boolean delete(Long id) {
        int index = findIndexById(id);
        listAccounts.remove(index);
        writeFile(listAccounts);
        return true;
    }

    @Override
    public List<Account> getAll() {
        return listAccounts;
    }

    @Override
    public Account findOne(Long id) {
        for (Account a : listAccounts) {
            if (a.getId().equals(id)) return a;
        }
        return null;
    }

    @Override
    public int findIndexById(Long id) {
        for (int i = 0; i < listAccounts.size(); i++) {
            if (listAccounts.get(i).getId().equals(id)) return i;
        }
        return -1;
    }
}
