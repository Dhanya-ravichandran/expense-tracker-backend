package com.expensetracker.service;

import com.expensetracker.dao.UserDao;
import com.expensetracker.entity.User;
import com.expensetracker.exception.UserNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private static final Logger logger =
            LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserDao userDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void registerUser(User user) {

        String encoded = passwordEncoder.encode(user.getPassword());

        logger.info("Password encoded successfully for {}", user.getEmail());

        user.setPassword(encoded);

        userDao.save(user);

        logger.info("New user registered: {}", user.getEmail());
    }

    @Override
    public boolean emailExists(String email) {
        return userDao.emailExists(email);
    }

    @Override
    public User login(String email, String password) {

        logger.info("Login attempt for {}", email);

        User user = userDao.findByEmail(email);

        if (user == null) {

            logger.warn("Failed login attempt for {}", email);

            throw new UserNotFoundException("Invalid Email or Password");
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {

            logger.warn("Failed login attempt for {}", email);

            throw new UserNotFoundException("Invalid Email or Password");
        }

        logger.info("User logged in successfully: {}", email);

        return user;
    }
}