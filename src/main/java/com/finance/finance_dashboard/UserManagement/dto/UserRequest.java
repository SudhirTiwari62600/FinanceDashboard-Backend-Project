package com.finance.finance_dashboard.UserManagement.dto;

import com.finance.finance_dashboard.UserManagement.entity.RoleType;
import lombok.Data;

@Data
public class UserRequest {

    private String name;
    private String email;
    private String password;
    private RoleType role;

}