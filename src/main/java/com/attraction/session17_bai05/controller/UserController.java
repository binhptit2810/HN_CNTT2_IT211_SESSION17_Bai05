package com.attraction.session17_bai05.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class UserController {

    @GetMapping("/profile/{userId}")
    @PreAuthorize("hasRole('ADMIN') or (hasRole('PLAYER') and #userId == authentication.name)")
    public String getProfile(@PathVariable String userId) {
        return "Profile for user " + userId;
    }

    @GetMapping("/admin/users")
    @Secured("ROLE_ADMIN")
    public String listUsers() {
        return "User list";
    }

    @DeleteMapping("/admin/users/{userId}")
    @Secured("ROLE_ADMIN")
    public String deleteUser(@PathVariable String userId) {
        return "Deleted user " + userId;
    }
}

