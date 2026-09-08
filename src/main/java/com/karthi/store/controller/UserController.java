package com.karthi.store.controller;


import com.karthi.store.model.User;
import com.karthi.store.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping
    public String register(@RequestBody User user){
        userService.createUser(user);
        return "user registered successfully";
    }

}
