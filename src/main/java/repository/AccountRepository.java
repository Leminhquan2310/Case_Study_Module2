package repository;

import dto.DatabaseManager;
import model.Account;

import java.util.List;

public class AccountRepository extends DatabaseManager<Account> {
    private List<Account> listAccounts;

    public AccountRepository() {
        super("src/main/resources/database/accounts.csv");
        listAccounts = readFile();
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
    public void add(Account account) {
        listAccounts.add(account);
        writeFile(listAccounts);
    }

    @Override
    public Account update(Long id, Account account) {
        int index = findIndexById(id);
        Account a = listAccounts.set(index, account);
        writeFile(listAccounts);
        return a;
    }

    @Override
    public void delete(Long id) {
        int index = findIndexById(id);
        listAccounts.remove(index);
        writeFile(listAccounts);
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

    public Account findByUsername(String username) {
        for (Account a : listAccounts) {
            if (a.getUsername().equals(username)) return a;
        }
        return null;
    }

}
