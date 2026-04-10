package com.finance.finance_dashboard.UserManagement.service;

import com.finance.finance_dashboard.UserManagement.dto.UserRequest;
import com.finance.finance_dashboard.UserManagement.entity.User;

import java.util.List;

public interface UserService {

    User createUser(UserRequest request);

    List<User> getAllUsers();

    User deactivateUser(Long id);

}