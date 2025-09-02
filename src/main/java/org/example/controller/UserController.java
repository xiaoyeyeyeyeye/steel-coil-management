package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.entity.User;
import org.example.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public User create(@RequestParam String jobNumber,
                       @RequestParam String phone,
                       @RequestParam String password,
                       @RequestParam String name,
                       @RequestParam String roleName) {
        return userService.createUser(jobNumber, phone, password, name, roleName);
    }
}
