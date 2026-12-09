package com.minibank.operations.commands;

import com.minibank.account.AccountService;
import com.minibank.console.ConsoleInput;
import com.minibank.operations.OperationCommand;
import org.springframework.stereotype.Component;

@Component
public class AccountCreateCommand implements OperationCommand
{
    private final AccountService accountService;
    private final ConsoleInput consoleInput;

    public AccountCreateCommand(AccountService accountService, ConsoleInput consoleInput) {
        this.accountService = accountService;
        this.consoleInput = consoleInput;
    }

    @Override
    public void execute() {
        System.out.println("Введите ID пользователя:");
        int userId = consoleInput.readInt();
        if(accountService.createAccount(userId)) {
            System.out.println("Аккаунт успешно создан!");
        } else {
            System.out.println("Ошибка!Повторите попытку!");
        }
    }
}
