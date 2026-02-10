package com.example.management.controller;

import com.example.management.model.User;
import com.example.management.repository.UserRepositoryImpl;
import com.example.management.service.UserService;
import com.example.management.service.UserServiceImpl;

import java.util.List;

public class UserController {

    private final UserService userService;

    public UserController() {
        UserRepositoryImpl userRepository = new UserRepositoryImpl();
        this.userService = new UserServiceImpl(userRepository);
    }

    public void addUser(User user) {
        userService.addUser(user);
        System.out.println("User added: " + user);
    }

    public void showAllUsers() {
        List<User> users = userService.getAllUsers();
        users.forEach(System.out::println);
    }

    public void showUser(Long id) {
        User user = userService.getUser(id);
        System.out.println(user != null ? user : "User not found");
    }

    public void deleteUser(Long id) {
        userService.deleteUser(id);
        System.out.println("User deleted with ID: " + id);
    }

    public static void main(String[] args) {
        UserController controller = new UserController();

        controller.addUser(new User(1L, "Alice", "alice@email.com"));
        controller.addUser(new User(2L, "Bob", "bob@email.com"));

        System.out.println("All users:");
        controller.showAllUsers();

        System.out.println("Get user ID 1:");
        controller.showUser(1L);

        controller.deleteUser(2L);
        System.out.println("All users after deletion:");
        controller.showAllUsers();
    }
}
