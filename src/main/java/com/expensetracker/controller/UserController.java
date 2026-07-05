package com.expensetracker.controller;

import com.expensetracker.dto.auth.AuthResponse;
import com.expensetracker.dto.auth.LoginRequest;
import com.expensetracker.dto.auth.RegisterRequest;
import com.expensetracker.dto.auth.UserResponse;
import com.expensetracker.entity.User;
import com.expensetracker.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private UserService userService;

    // ==========================
    // Register
    // ==========================

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @RequestBody RegisterRequest request) {

        if (userService.emailExists(request.getEmail())) {

            return ResponseEntity.badRequest()
                    .body(new AuthResponse("Email already exists", null));
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        userService.registerUser(user);

        UserResponse response = new UserResponse();
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return ResponseEntity.ok(
                new AuthResponse(
                        "User Registered Successfully",
                        response
                )
        );
    }

    // ==========================
    // Login
    // ==========================

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request,
            HttpSession session) {

        User user = userService.login(
                request.getEmail(),
                request.getPassword());

        session.setAttribute("loggedInUser", user);

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return ResponseEntity.ok(
                new AuthResponse(
                        "Login Successful",
                        response
                )
        );
    }

    // ==========================
    // Current User
    // ==========================

    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return ResponseEntity.status(401).build();
        }

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Logout
    // ==========================

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpSession session) {

        session.invalidate();

        return ResponseEntity.ok("Logged Out Successfully");
    }

}