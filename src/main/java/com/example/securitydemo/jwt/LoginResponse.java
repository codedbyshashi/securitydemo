package com.example.securitydemo.jwt;

import java.util.List;

public class LoginResponse {
    private String jwrToken;

    private String username;
    private List<String> roles;

    public LoginResponse(String jwrToken, String username, List<String> roles) {
        this.jwrToken = jwrToken;
        this.username = username;
        this.roles = roles;
    }

    public String getJwrToken() {
        return jwrToken;
    }

    public void setJwrToken(String jwrToken) {
        this.jwrToken = jwrToken;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
