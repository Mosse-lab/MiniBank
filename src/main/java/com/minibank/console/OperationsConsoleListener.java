package com.minibank.console;

import com.minibank.operations.ConsoleOperationType;
import com.minibank.operations.OperationCommand;
import com.minibank.operations.commands.*;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Component
public class OperationsConsoleListener {
    private ConsoleInput consoleInput;
    private Map<ConsoleOperationType, OperationCommand> commands;

    public OperationsConsoleListener(ConsoleInput consoleInput, List<OperationCommand> operations) {
        this.consoleInput = consoleInput;

        commands = new HashMap<>();
        for (OperationCommand operation : operations) {
            if (operation instanceof UserCreateCommand) {
                commands.put(ConsoleOperationType.USER_CREATE, operation);
            } else if (operation instanceof ShowAllUsersCommand) {
                commands.put(ConsoleOperationType.SHOW_ALL_USERS, operation);
            } else if (operation instanceof AccountWithdrawCommand) {
                commands.put(ConsoleOperationType.ACCOUNT_WITHDRAW, operation);
            } else if (operation instanceof AccountTransferCommand) {
                commands.put(ConsoleOperationType.ACCOUNT_TRANSFER, operation);
            } else if (operation instanceof AccountDepositCommand) {
                commands.put(ConsoleOperationType.ACCOUNT_DEPOSIT, operation);
            } else if (operation instanceof AccountCreateCommand) {
                commands.put(ConsoleOperationType.ACCOUNT_CREATE, operation);
            } else if (operation instanceof AccountCloseCommand) {
                commands.put(ConsoleOperationType.ACCOUNT_CLOSE, operation);
            }
        }
    }

    public void start() {
        showCommands();
        while (true) {
            try {
                String line = consoleInput.readLine().trim().toUpperCase();
                if (line.equals("EXIT")) {
                    return;
                }
                try {
                    ConsoleOperationType operationType = ConsoleOperationType.valueOf(line);
                    commands.get(operationType).execute();
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid command!");
                }
            } catch (NoSuchElementException e) {
                break;
            }
        }
    }

    public void showCommands() {
        System.out.println("Доступные команды:\n" +
                "\n" +
                "USER_CREATE       - создать пользователя\n" +
                "SHOW_ALL_USERS    - показать всех пользователей\n" +
                "ACCOUNT_CREATE    - создать банковский счёт\n" +
                "ACCOUNT_DEPOSIT   - пополнить счёт\n" +
                "ACCOUNT_WITHDRAW  - снять деньги со счёта\n" +
                "ACCOUNT_TRANSFER  - перевести деньги между счетами\n" +
                "ACCOUNT_CLOSE     - закрыть счёт\n" +
                "EXIT              - выйти из приложения\n" +
                "\n" +
                "Введите команду:");
    }
}