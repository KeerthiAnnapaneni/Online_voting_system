package com.example.voting.service;

import com.example.voting.model.User;
import com.example.voting.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User registerUser(User user) {
        return userRepository.save(user);
    }

    public User loginUser(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public boolean hasUserVoted(Long userId) {
        Optional<User> user = userRepository.findById(userId);
        return user.map(User::isHasVoted).orElse(false);
    }

    public void markUserAsVoted(Long userId) {
        userRepository.findById(userId).ifPresent(user -> {
            user.setHasVoted(true);
            userRepository.save(user);
        });
    }
}

