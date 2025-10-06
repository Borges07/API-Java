package com.example.GerAPI.controller;

import com.example.GerAPI.model.User;
import com.example.GerAPI.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserRepository userRepository;

    public UserController (UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @PostMapping
    public void addUser (@RequestBody User user) {
        userRepository.save(user);
    }

    @GetMapping
    public List <User> listAllUsers () {
        return userRepository.findAll();
    }


}
