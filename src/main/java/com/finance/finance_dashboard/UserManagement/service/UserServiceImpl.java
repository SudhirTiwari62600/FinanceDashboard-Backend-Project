package com.finance.finance_dashboard.UserManagement.service;

import com.finance.finance_dashboard.UserManagement.dto.UserRequest;
import com.finance.finance_dashboard.UserManagement.entity.*;
import com.finance.finance_dashboard.UserManagement.repository.RoleRepository;
import com.finance.finance_dashboard.UserManagement.repository.UserRepository;
import com.finance.finance_dashboard.UserManagement.service.UserService;
import com.finance.finance_dashboard.UserManagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User createUser(UserRequest request) {

        Role role = roleRepository.findByName(request.getRole())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .status(UserStatus.ACTIVE)
                .role(role)
                .build();

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User deactivateUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setStatus(UserStatus.INACTIVE);

        return userRepository.save(user);
    }
}