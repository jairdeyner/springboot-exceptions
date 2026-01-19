package com.jair.exceptions.springboot_exceptions.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jair.exceptions.springboot_exceptions.exceptions.UserNotFoundException;
import com.jair.exceptions.springboot_exceptions.models.domain.User;
import com.jair.exceptions.springboot_exceptions.services.IUserService;

@RestController
@RequestMapping("/api")
public class AppController {

    private final IUserService userService;

    public AppController(IUserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String index() {
        // int value = 10 / 0;
        int value = Integer.parseInt("10x");

        System.out.println(value);

        return "ok 200";
    }

    @GetMapping("/user/{id}")
    public User showUser(@PathVariable Long id) {
        return userService.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
    }
}
