package com.minibank.user;

import com.minibank.account.Account;

import java.util.ArrayList;
import java.util.List;

public class User
{
    private String login;
    private int id;
    private List<Account> accountList = new ArrayList<>();      //список счетов

    public User(String login, int id, List<Account> accountList) {
        this.login = login;
        this.id = id;
        this.accountList = accountList;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Account> getAccountList() {
        return accountList;
    }

    public void setAccountList(List<Account> accountList) {
        this.accountList = accountList;
    }

    @Override
    public String toString() {
        return "ID: " + getId() + " | Login: " + getLogin() + "\nАккаунты: " + (getAccountList().size() > 0 ? getAccountList() : "Нет");
    }
}
