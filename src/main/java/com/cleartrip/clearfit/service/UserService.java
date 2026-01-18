package com.cleartrip.clearfit.service;

import com.cleartrip.clearfit.model.User;
import com.cleartrip.clearfit.exception.DuplicateUserException;

import java.util.*;

public class UserService {
    private final Map<String, User> users = new HashMap<>();

    public void register(String name) {
        if (users.containsKey(name)) {
            throw new DuplicateUserException("User with name '" + name + "' already exists.");
        }
        users.put(name, new User(name));
        System.out.println("[USER REGISTERED] New user added: " + name);
    }

    public User getUser(String name) {
        System.out.println("[USER FETCH] Fetching user: " + name);
        return users.get(name);
    }

    public Collection<User> getAllUsers() {
        System.out.println("[USER LIST] Fetching all registered users. Count: " + users.size());
        return users.values();
    }
}