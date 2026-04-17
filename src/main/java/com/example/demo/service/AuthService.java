package com.example.demo.service;

import com.example.demo.model.Admin;
import com.example.demo.repository.AdminRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AdminRepository repo;

    public AuthService(AdminRepository repo) {
        this.repo = repo;
    }

    public String login(Admin admin) {

        Admin a = repo.findByUsernameAndPassword(
                admin.getUsername(),
                admin.getPassword()
        );

        if (a != null) {
            return "Login successful";
        } else {
            return "Invalid credentials";
        }
    }
}
