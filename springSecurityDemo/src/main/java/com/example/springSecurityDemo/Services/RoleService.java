package com.example.springSecurityDemo.Services;

import com.example.springSecurityDemo.Dtos.RoleRegistrationRequestDto;
import com.example.springSecurityDemo.Dtos.RoleRegistrationResponseDto;
import com.example.springSecurityDemo.Entity.Role;
import com.example.springSecurityDemo.Repository.RoleRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoleService {
    RoleRepo roleRepo;

    public RoleService(RoleRepo roleRepo){
        this.roleRepo = roleRepo;

    }

    //To ADD Role
    @Transactional
    public RoleRegistrationResponseDto addRoleToDb(RoleRegistrationRequestDto roleRegistrationRequestDto){
        Role role = ConvertRequestAndResponseToEntity.roleRegistrationRequestDtoToRole(roleRegistrationRequestDto);
        Role savedRole = roleRepo.save(role);
        return ConvertRequestAndResponseToEntity.roleToRoleRegistrationResponseDto(savedRole);
    }

    //To fetch All Roles
    public List<Role> getAllRoles(){
        List<Role> roles = roleRepo.findAll();
        return roles;
    }

    //To fetch Role by id
    @Transactional
    public RoleRegistrationResponseDto getById(Long id){
        Role role = roleRepo.findById(id).orElseThrow(() -> new RuntimeException("Element Not Found"));
        return ConvertRequestAndResponseToEntity.roleToRoleRegistrationResponseDto(role);
    }

    //To delete Role by id
    @Transactional
    public void deleteById(Long id){
        Role roleToBeDeleted = roleRepo.findById(id).orElseThrow(() -> new RuntimeException("Element Not Found"));

        roleRepo.delete(roleToBeDeleted);
    }

}
