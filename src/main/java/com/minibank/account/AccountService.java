package com.minibank.account;

import com.minibank.user.User;
import com.minibank.user.UserService;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AccountService
{
    private int nextId = 1;
    private Map<Integer, Account> accountMap = new HashMap<>();
    private UserService userService;
    private AccountProperties accountProperties;

    public AccountService(UserService userService, AccountProperties accountProperties) {
        this.userService = userService;
        this.accountProperties = accountProperties;
    }

    public boolean createAccount(int userId) {
        User user = userService.getUserId(userId);
        if (user == null) {
            return false;
        }
        Account account = new Account(nextId, userId, accountProperties.getDefaultAmount());
        user.getAccountList().add(account);
        accountMap.put(nextId, account);
        nextId++;
        return true;
    }

    public Account getAccountById(int id) {
        if (accountMap.containsKey(id)) {
            return accountMap.get(id);
        }
        return null;
    }

    public void getAllAccounts() {
        for (Map.Entry<Integer, Account> entry : accountMap.entrySet()) {
            System.out.println(entry);
        }
    }

    public boolean deposit(int id,
                        int deposit) {
        if (accountMap.containsKey(id)) {
            if (deposit > 0) {
                accountMap.get(id).setMoneyAmount(accountMap.get(id).getMoneyAmount() + deposit);
                return true;
            }
        }
        return false;
    }

    public boolean withdraw(int id,
                         int withdraw) {
        if (accountMap.containsKey(id)) {
            if (withdraw > 0) {
                if (accountMap.get(id).getMoneyAmount() >= withdraw) {
                    accountMap.get(id).setMoneyAmount(accountMap.get(id).getMoneyAmount() - withdraw);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean transfer(int senderAccountId,
                         int receiverAccountId,
                         int amount) {
        if (accountMap.containsKey(senderAccountId) && accountMap.containsKey(receiverAccountId)) {
            if (amount > 0) {
                if (accountMap.get(senderAccountId).getMoneyAmount() >= amount) {
                    if(senderAccountId != receiverAccountId) {
                        if (accountMap.get(senderAccountId).getUserId() == accountMap.get(receiverAccountId).getUserId()) {
                            accountMap.get(senderAccountId).setMoneyAmount(accountMap.get(senderAccountId).getMoneyAmount() - amount);
                            accountMap.get(receiverAccountId).setMoneyAmount(accountMap.get(receiverAccountId).getMoneyAmount() + amount);
                            return true;
                        } else {
                            int receivedAmount = (int) (amount * (1 - accountProperties.getTransferCommission()));
                            accountMap.get(senderAccountId).setMoneyAmount(accountMap.get(senderAccountId).getMoneyAmount() - amount);
                            accountMap.get(receiverAccountId).setMoneyAmount(accountMap.get(receiverAccountId).getMoneyAmount() + receivedAmount);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean closeAccount(int accountId) {
        Account account = getAccountById(accountId);
        if(account == null) {
            return false;
        }
        User user = userService.getUserId(account.getUserId());
        List<Account> accountList = user.getAccountList();
        if (accountList.size() == 1) {
            return false;
        }
        Account minAccount = null;
        for (int i = 0; i < accountList.size(); i++) {
            if (minAccount == null) {
                if (accountList.get(i) == account) {
                    continue;
                }
                minAccount = accountList.get(i);
            } else if (accountList.get(i).getId() != accountId && minAccount.getId() > accountList.get(i).getId()) {
                minAccount = accountList.get(i);
            }
        }
        minAccount.setMoneyAmount(minAccount.getMoneyAmount() + account.getMoneyAmount());
        user.getAccountList().remove(account);
        accountMap.remove(accountId);
        return true;
    }
}
