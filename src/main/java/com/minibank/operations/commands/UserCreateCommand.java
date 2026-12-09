package com.minibank.operations.commands;

import com.minibank.console.ConsoleInput;
import com.minibank.operations.OperationCommand;
import com.minibank.user.UserService;
import org.springframework.stereotype.Component;

@Component
public class UserCreateCommand implements OperationCommand
{
    private final UserService userService;
    private final ConsoleInput consoleInput;

    public UserCreateCommand(UserService userService, ConsoleInput consoleInput) {
        this.userService = userService;
        this.consoleInput = consoleInput;
    }

    @Override
    public void execute() {
        System.out.println("Введите логин:");
        String login = consoleInput.readLine();
        if(userService.createUser(login)) {
            System.out.println("Пользователь успешно создан!");
        } else {
            System.out.println("Ошибка!Повторите попытку!");
        }
    }
}
