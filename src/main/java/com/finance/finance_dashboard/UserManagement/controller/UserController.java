package com.finance.finance_dashboard.UserManagement.controller;

import com.finance.finance_dashboard.UserManagement.dto.UserRequest;
import com.finance.finance_dashboard.UserManagement.entity.User;
import com.finance.finance_dashboard.UserManagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

@PostMapping
@PreAuthorize("hasRole('ADMIN')")
public User createUser(@RequestBody UserRequest request) {
    return userService.createUser(request);
}

@GetMapping
@PreAuthorize("hasRole('ADMIN')")
public List<User> getUsers() {
    return userService.getAllUsers();
}

    @PutMapping("/{id}/deactivate")
    @PreAuthorize("hasRole('ADMIN')")
    public User deactivateUser(@PathVariable Long id) {
        return userService.deactivateUser(id);
    }
}