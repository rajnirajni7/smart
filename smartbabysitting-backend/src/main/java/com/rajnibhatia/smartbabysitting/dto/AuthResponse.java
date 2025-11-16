package com.rajnibhatia.smartbabysitting.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {
    private String token;
    private Long userId;
    private String role;
    private String fullName;
    private String email;
}

