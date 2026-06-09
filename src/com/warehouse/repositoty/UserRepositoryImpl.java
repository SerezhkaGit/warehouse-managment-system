package com.warehouse.repositoty;

import com.warehouse.model.User;

import java.util.HashMap;
import java.util.Map;

public class UserRepositoryImpl implements  UserRepository{
    private Map<String, User>  users = new HashMap<>();

    @Override
    public void save(User user) {
        users.put(user.getLogin(),user);
    }

    @Override
    public User findByLogin(String login) {
        return users.get(login);
    }

}
