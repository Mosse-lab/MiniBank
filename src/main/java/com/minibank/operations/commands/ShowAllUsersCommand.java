package com.minibank.operations.commands;

import com.minibank.operations.OperationCommand;
import com.minibank.user.User;
import com.minibank.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Component
public class ShowAllUsersCommand implements OperationCommand
{
    private final UserService userService;

    public ShowAllUsersCommand(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void execute() {
        Collection<User> users = userService.getAllUsers();
        if(users.size() == 0) {
            System.out.println("Нет пользователей");
            return;
        }
        for(User user : users) {
            System.out.println(user);
        }
    }
}
