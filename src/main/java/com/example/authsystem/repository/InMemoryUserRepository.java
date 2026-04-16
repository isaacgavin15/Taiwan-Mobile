package com.example.authsystem.repository;

import com.example.authsystem.model.UserAccount;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class InMemoryUserRepository {

    private final ConcurrentMap<String, UserAccount> users = new ConcurrentHashMap<>();

    public Optional<UserAccount> findByEmail(String email) {
        return Optional.ofNullable(users.get(email));
    }

    public boolean existsByEmail(String email) {
        return users.containsKey(email);
    }

    public UserAccount save(UserAccount userAccount) {
        users.put(userAccount.getEmail(), userAccount);
        return userAccount;
    }
}