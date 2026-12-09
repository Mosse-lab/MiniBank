package com.minibank.user;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Component
public class UserService
{
    private Map<Integer, User> userMap = new HashMap<>();
    private int nextId = 1;

    public UserService() {
    }

    public boolean createUser(String login) {
        if(login.isBlank()) {
            return false;
        }
        for(User user : userMap.values()) {
            if(user.getLogin().equals(login)) {
                return false;
            }
        }
        User user = new User(login, nextId, new ArrayList<>());
        userMap.put(nextId, user);
        nextId++;
        return true;
    }

    public User getUserId(int id) {
        if(userMap.containsKey(id)) {
            return userMap.get(id);
        }
        return null;
    }

    public Collection<User> getAllUsers() {
        return userMap.values();
    }
}
