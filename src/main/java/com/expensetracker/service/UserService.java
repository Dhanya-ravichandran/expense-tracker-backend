package com.expensetracker.service;

import com.expensetracker.entity.User;

public interface UserService {

    void registerUser(User user);

    boolean emailExists(String email);

    User login(String email, String password);
}