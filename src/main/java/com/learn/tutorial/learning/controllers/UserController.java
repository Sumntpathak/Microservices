package com.learn.tutorial.learning.controllers;

import com.learn.tutorial.learning.dto.UserDTO;
import com.learn.tutorial.learning.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/hello")
    public String welCome(){
        return "hello Spring";
    }

    @GetMapping("/user")
    public List<UserDTO> getAllUser(){
        return userService.getAllUsers();
    }

    @GetMapping("user/{id}")
    public UserDTO getUser(@PathVariable int id){
        return userService.getUserById(id);
    }

    @PostMapping("/user")
    public UserDTO createUser(@RequestBody UserDTO user){
         return userService.createUser(user);
    }

}
