package com.Shopping;

import java.util.HashMap;
import java.util.Map;

// 用户管理
class UserService {
    private final Map<String, User> users = new HashMap<>();

    public boolean userExists(String username) {
        return users.containsKey(username);
    }

    public void register(String username, String password) {
        users.put(username, new User(username, password));
    }

    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}

