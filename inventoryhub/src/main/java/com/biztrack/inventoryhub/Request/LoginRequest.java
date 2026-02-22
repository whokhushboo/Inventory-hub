package com.biztrack.inventoryhub.Request;


import lombok.Data;

@Data
    public class LoginRequest {
        private String usernameOrEmail;
        private String password;
    }


