package com.example.management.service;

import com.example.management.model.User;
import java.util.List;

public interface UserService {
    void addUser(User user);
    User getUser(Long id);
    List<User> getAllUsers();
    void deleteUser(Long id);
}
