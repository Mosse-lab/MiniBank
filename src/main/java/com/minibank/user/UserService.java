package com.minibank.user;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Component
public class UserService
{
    private Map<Integer, User> userMap = new HashMap<>();
    private int nextId = 1;

    public UserService() {
    }

    public void createUser(String login) {
        for(User user : userMap.values()) {
            if(user.getLogin().equals(login)) {
                return;
            }
        }
        User user = new User(login, nextId, new ArrayList<>());
        userMap.put(nextId, user);
        nextId++;
    }

    public User getUserId(int id) {
        if(userMap.containsKey(id)) {
            return userMap.get(id);
        } else {
            return null;
        }
    }
}
