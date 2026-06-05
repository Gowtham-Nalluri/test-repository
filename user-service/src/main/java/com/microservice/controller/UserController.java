package com.microservice.controller;

import com.microservice.pojo.User;
import com.microservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/user")
    private User saveUser(@RequestBody User user){
        return userService.saveUser(user);
    }

    @GetMapping("/user/{userId}")
    private User getUserById(@PathVariable final String userId) throws Exception{
        return userService.getUserById(userId).orElseThrow(() -> new Exception("User not found"));
    }

    @GetMapping("/user/all")
    private List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}
