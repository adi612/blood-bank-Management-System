package com.example.blood.bank.management.service;

import com.example.blood.bank.management.model.User;
import com.example.blood.bank.management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public String register(User user) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            return "Username already exists";
        }
        userRepository.save(user);
        return "User registered successfully";
    }

    public boolean login(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password) != null;
    }
}
