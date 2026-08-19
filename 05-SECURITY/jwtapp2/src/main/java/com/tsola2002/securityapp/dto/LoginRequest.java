package com.tsola2002.securityapp.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
