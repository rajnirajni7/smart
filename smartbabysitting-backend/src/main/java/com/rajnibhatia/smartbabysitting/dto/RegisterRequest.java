package com.rajnibhatia.smartbabysitting.dto;

import com.rajnibhatia.smartbabysitting.model.enums.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String fullName;
    private String email;
    private String password;
    private Role role = Role.PARENT;  // DEFAULT ROLE
}


