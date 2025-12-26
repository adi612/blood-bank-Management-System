package com.example.blood.bank.management.controller;

import com.example.blood.bank.management.model.User;
import com.example.blood.bank.management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        boolean isValid = userService.login(user.getUsername(), user.getPassword());
        return isValid ? "Login successful" : "Invalid credentials";
    }
}
