package com.example.app.dto;

public class LoginResponse {

    private Long id;
    private String loginId;
    private String userName;

    public LoginResponse(Long id, String loginId, String userName) {
        this.id = id;
        this.loginId = loginId;
        this.userName = userName;
    }

    public Long getId() {
        return id;
    }

    public String getLoginId() {
        return loginId;
    }

    public String getUserName() {
        return userName;
    }
}