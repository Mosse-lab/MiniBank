package com.minibank.operations.commands;

import com.minibank.account.AccountService;
import com.minibank.console.ConsoleInput;
import com.minibank.operations.OperationCommand;
import org.springframework.stereotype.Component;

@Component
public class AccountCloseCommand implements OperationCommand {
    private final AccountService accountService;
    private final ConsoleInput consoleInput;

    public AccountCloseCommand(AccountService accountService, ConsoleInput consoleInput) {
        this.accountService = accountService;
        this.consoleInput = consoleInput;
    }

    @Override
    public void execute() {
        System.out.println("Введите ID аккаунта который хотите закрыть:");
        int idClose = consoleInput.readInt();
        try {
            if (accountService.closeAccount(idClose)) {
                System.out.println("Аккаунт успешно закрыт!");
            } else {
                System.out.println("Ошибка!Повторите попытку!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
