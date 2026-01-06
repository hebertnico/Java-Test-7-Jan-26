package com.practicaltest.getpost.controllers;

// import java.util.List;

import org.springframework.web.bind.annotation.*;

// import com.practicaltest.getpost.models.dto.responses.UserResponse;
import com.practicaltest.getpost.services.UserService;

@RestController
@RequestMapping("api/users")
public class UserController {
    
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // @GetMapping
    // public List<UserResponse> getUsers() {
    //     return userService.getAllUsers();
    // }

    @GetMapping
    public String getUsers() {
        return userService.getAllUsers();
    }
}
