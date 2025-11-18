package com.Bankapp.service;

import com.Bankapp.entity.User;
import com.Bankapp.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public User registerUser(User user) {
        repo.findByEmail(user.getEmail()).ifPresent(u -> {
            throw new RuntimeException("Email already registered: " + user.getEmail());
        });
        return repo.save(user);
    }

    public User getUserByEmail(String email) {
        return repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }

    public Long getUserIdByEmail(String email) {
        return repo.finduserIdByEmail(email)
                .orElseThrow(() -> new RuntimeException("User ID not found for email: " + email));
    }

    public String getUserNameById(Long userId) {
        return repo.findNameById(userId)
                .orElseThrow(() -> new RuntimeException("User name not found for ID: " + userId));
    }
    public User getById(Long userId) {
        return repo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User name not found for ID: " + userId));
    }
}
