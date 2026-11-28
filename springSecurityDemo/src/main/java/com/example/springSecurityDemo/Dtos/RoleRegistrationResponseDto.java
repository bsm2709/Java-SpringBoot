package com.example.springSecurityDemo.Dtos;

public class RoleRegistrationResponseDto {

    private String roleName;

    private String message;

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
