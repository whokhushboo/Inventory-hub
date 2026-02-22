package com.biztrack.inventoryhub.Request;

import lombok.Data;

@Data
public class SignupRequest {
    private String name;
    private String username;
    private String email;
    private String password;
    private String role; // Optional, default USER
}

