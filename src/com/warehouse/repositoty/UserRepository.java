package com.warehouse.repositoty;

import com.warehouse.model.User;

public interface UserRepository {
    void save(User user);

    User findByLogin(String login);

}
