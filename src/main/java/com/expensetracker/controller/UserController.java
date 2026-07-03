package com.expensetracker.controller;

import com.expensetracker.entity.User;
import com.expensetracker.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // ==========================
    // User Registration
    // ==========================
    @PostMapping("/register")
    @ResponseBody
    public ResponseEntity<String> registerUser(
            @Valid @ModelAttribute User user,
            BindingResult result) {

        if (result.hasErrors()) {

            StringBuilder errors = new StringBuilder();

            result.getFieldErrors().forEach(error ->
                    errors.append(error.getField())
                            .append(" : ")
                            .append(error.getDefaultMessage())
                            .append("\n"));

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(errors.toString());
        }

        if (userService.emailExists(user.getEmail())) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Email already exists");
        }

        userService.registerUser(user);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User Registered Successfully");
    }

    // ==========================
    // User Login
    // ==========================
    @GetMapping("/login")
    @ResponseBody
    public ResponseEntity<String> login(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            HttpSession session) {

        User user = userService.login(email, password);

        session.setAttribute("loggedInUser", user);

        return ResponseEntity
                .ok("Login Successful. Welcome " + user.getName());
    }

    // ==========================
    // User Logout
    // ==========================
    @GetMapping("/logout")
    @ResponseBody
    public ResponseEntity<String> logout(HttpSession session) {

        session.invalidate();

        return ResponseEntity
                .ok("Logged Out Successfully");
    }
}