package com.example.springSecurityDemo.Controllers;

import com.example.springSecurityDemo.Dtos.RoleRegistrationRequestDto;
import com.example.springSecurityDemo.Dtos.RoleRegistrationResponseDto;
import com.example.springSecurityDemo.Entity.Role;
import com.example.springSecurityDemo.Services.AuthService;
import com.example.springSecurityDemo.Services.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/roles")
public class RoleController {
    AuthService authService;
    RoleService roleService;

    public RoleController(AuthService authService, RoleService roleService){
        this.authService = authService;
        this.roleService = roleService;
    }

    //ALL ENDPOINTS RELATED TO ROLES

    @PostMapping
    public ResponseEntity<RoleRegistrationResponseDto> addRoles(@RequestBody RoleRegistrationRequestDto roleRegistrationRequestDto){
        return ResponseEntity.ok(roleService.addRoleToDb(roleRegistrationRequestDto));
    }

    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles(){
        return ResponseEntity.ok(roleService.getAllRoles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoleRegistrationResponseDto> getRoleById(@PathVariable Long id){
        return ResponseEntity.ok(roleService.getById(id));
    }

    @DeleteMapping
    public ResponseEntity<String> deleteRoles(@PathVariable Long id){

        roleService.deleteById(id);
        return ResponseEntity.ok("Student Deleted successfully");
    }

    @GetMapping("/csrf")
    public CsrfToken createToken(CsrfToken csrfToken){

        return csrfToken;
    }
}
