package com.expensetracker.dao;

import com.expensetracker.entity.User;

public interface UserDao {

    void save(User user);

    boolean emailExists(String email);

    User findByEmail(String email);
}