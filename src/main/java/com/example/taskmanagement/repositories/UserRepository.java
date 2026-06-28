package com.example.taskmanagement.repositories;

import com.example.taskmanagement.models.User;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    private final List<User> users = new ArrayList<>();

    public UserRepository() {
        users.add(new User(1L, "nguyenvana", "ana@gmail.com", "ADMIN"));
        users.add(new User(2L, "tranvanb", "banb@gmail.com", "USER"));
        users.add(new User(3L, "lethic", "chile@gmail.com", "USER"));
    }

    public List<User> findAll() {
        return users;
    }
}