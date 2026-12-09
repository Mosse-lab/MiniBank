package com.minibank.operations.commands;

import com.minibank.account.AccountService;
import com.minibank.console.ConsoleInput;
import com.minibank.operations.OperationCommand;
import org.springframework.stereotype.Component;

@Component
public class AccountDepositCommand implements OperationCommand
{
    private final AccountService accountService;
    private final ConsoleInput consoleInput;

    public AccountDepositCommand(AccountService accountService, ConsoleInput consoleInput) {
        this.accountService = accountService;
        this.consoleInput = consoleInput;
    }

    @Override
    public void execute() {
        System.out.println("Введите ID аккаунта:");
        int accountId = consoleInput.readInt();
        System.out.println("Введите сумму пополнения:");
        int amount = consoleInput.readInt();
        if(accountService.deposit(accountId, amount)) {
            System.out.println("Пополнение успешно!");
        } else {
            System.out.println("Error!Repeat please!");
        }
    }
}
