package com.example.authsystem.service;

import com.example.authsystem.exception.DuplicateEmailException;
import com.example.authsystem.exception.InvalidCredentialsException;
import com.example.authsystem.exception.UserNotFoundException;
import com.example.authsystem.model.UserAccount;
import com.example.authsystem.repository.InMemoryUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final InMemoryUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(InMemoryUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(String email, String password) {
        if (userRepository.existsByEmail(email)) {
            throw new DuplicateEmailException("A user with this email already exists.");
        }

        String encodedPassword = passwordEncoder.encode(password);
        UserAccount userAccount = new UserAccount(email, encodedPassword);
        userRepository.save(userAccount);
    }

    public void login(String email, String password) {
        UserAccount userAccount = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found."));

        if (!passwordEncoder.matches(password, userAccount.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password.");
        }
    }
}