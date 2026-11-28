package com.example.springSecurityDemo.Dtos;

public class UserResponseDto {

    private String userName;

    private String message = "Registration is successfull";

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
