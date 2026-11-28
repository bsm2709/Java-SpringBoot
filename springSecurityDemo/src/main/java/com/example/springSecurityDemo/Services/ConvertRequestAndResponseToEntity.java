package com.example.springSecurityDemo.Services;

import com.example.springSecurityDemo.Dtos.RoleRegistrationRequestDto;
import com.example.springSecurityDemo.Dtos.RoleRegistrationResponseDto;
import com.example.springSecurityDemo.Entity.Role;

public class ConvertRequestAndResponseToEntity {


    //DTO only for roles
    public static Role roleRegistrationRequestDtoToRole(RoleRegistrationRequestDto roleRegistrationRequestDto) {
        Role role = new Role();
        role.setRoleName(roleRegistrationRequestDto.getRoleName());
        return role;
    }

    public static RoleRegistrationResponseDto roleToRoleRegistrationResponseDto(Role role) {
        RoleRegistrationResponseDto roleRegistrationResponseDto = new RoleRegistrationResponseDto();
        roleRegistrationResponseDto.setRoleName(role.getRoleName());
        return roleRegistrationResponseDto;
    }



}
