package com.minibank.operations.commands;

import com.minibank.account.AccountService;
import com.minibank.console.ConsoleInput;
import com.minibank.operations.OperationCommand;
import org.springframework.stereotype.Component;

@Component
public class AccountWithdrawCommand implements OperationCommand
{
    private final ConsoleInput consoleInput;
    private final AccountService accountService;

    public AccountWithdrawCommand(ConsoleInput consoleInput, AccountService accountService) {
        this.consoleInput = consoleInput;
        this.accountService = accountService;
    }

    @Override
    public void execute() {
        System.out.println("Введите ID аккаунта:");
        int id = consoleInput.readInt();
        System.out.println("Введите сумму списания:");
        int withdrawalAmount = consoleInput.readInt();
        if(accountService.withdraw(id, withdrawalAmount)) {
            System.out.println("Списание успешно!");
        } else {
            System.out.println("Error!Repeat please!");
        }
    }
}
