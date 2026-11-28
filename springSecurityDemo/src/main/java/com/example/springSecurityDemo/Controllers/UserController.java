package com.example.springSecurityDemo.Controllers;


import com.example.springSecurityDemo.Dtos.UserRequestDto;
import com.example.springSecurityDemo.Dtos.UserResponseDto;
import com.example.springSecurityDemo.Services.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/users")
public class UserController {

    AuthService authService;

    public UserController(AuthService authService){
        this.authService = authService;
    }

//    @GetMapping
//    public ResponseEntity<String> register(){
//
//        return ResponseEntity.ok("All Students Got");
//    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> addUser(@RequestBody UserRequestDto userRequestDto){
        return ResponseEntity.ok(authService.registerUser(userRequestDto));
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> loginUser(@RequestBody UserRequestDto userRequestDto){
        return ResponseEntity.ok(authService.loginUser(userRequestDto));
    }

//    @PutMapping
//    public ResponseEntity<String> updateStudents(){
//
//        return ResponseEntity.ok("Student updated successfully");
//    }
//
//    @DeleteMapping
//    public ResponseEntity<String> deleteStudents(){
//
//        return ResponseEntity.ok("Student Deleted successfully");
//    }

    @GetMapping("/csrf")
    public CsrfToken createToken(CsrfToken csrfToken){

        return csrfToken;
    }
}
