package com.minibank.operations.commands;

import com.minibank.account.AccountService;
import com.minibank.console.ConsoleInput;
import com.minibank.operations.OperationCommand;
import org.springframework.stereotype.Component;

@Component
public class AccountTransferCommand implements OperationCommand
{
    private final ConsoleInput consoleInput;
    private final AccountService accountService;

    public AccountTransferCommand(ConsoleInput consoleInput, AccountService accountService) {
        this.consoleInput = consoleInput;
        this.accountService = accountService;
    }

    @Override
    public void execute() {
        System.out.println("Введите ID аккаунта отправителя:");
        int senderAccountId = consoleInput.readInt();
        System.out.println("Введите ID аккаунта получателя:");
        int receiverAccountId = consoleInput.readInt();
        System.out.println("Введите сумму перевода:");
        int amountTransfer = consoleInput.readInt();
        if(accountService.transfer(senderAccountId, receiverAccountId, amountTransfer)) {
            System.out.println("Перевод прошел успешно");
        } else {
            System.out.println("Ошибка!Повторите попытку");
        }
    }
}
