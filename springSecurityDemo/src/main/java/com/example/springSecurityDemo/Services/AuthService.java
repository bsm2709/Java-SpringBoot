package com.example.springSecurityDemo.Services;

import com.example.springSecurityDemo.Dtos.UserRequestDto;
import com.example.springSecurityDemo.Dtos.UserResponseDto;
import com.example.springSecurityDemo.Entity.User;
import com.example.springSecurityDemo.Repository.RoleRepo;
import com.example.springSecurityDemo.Repository.UserRepo;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    RoleRepo roleRepo;
    UserRepo userRepo;
    PasswordEncoder passwordEncoder;

    public AuthService(RoleRepo roleRepo, UserRepo userRepo, PasswordEncoder passwordEncoder){
        this.roleRepo = roleRepo;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    //Register
    @Transactional
    public UserResponseDto registerUser(UserRequestDto userRequestDto){
        User user1 = new User();

        user1.setUsername(userRequestDto.getUserName());
        String encodedPassword = passwordEncoder.encode(userRequestDto.getPassword());
        user1.setPassword(encodedPassword);
        user1.setEnabled(true);


        //Save to db
        userRepo.save(user1);

        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setUserName(user1.getUsername());
        userResponseDto.setMessage("Registration successful!.....");

        return userResponseDto;
    }

    //Login
    public UserResponseDto loginUser(UserRequestDto userRequestDto){

        User userToCheck = new User();
        userToCheck.setUsername((userRequestDto.getUserName()));
        userToCheck.setPassword(userRequestDto.getPassword());

        User user = userRepo.findByusername(userToCheck.getUsername()).orElseThrow(() ->new RuntimeException("UserName or Password Incorrect") );

        boolean correctPassword = passwordEncoder.matches(userRequestDto.getPassword(), user.getPassword());

        if(!correctPassword){
            throw new RuntimeException("UserName or Password Incorrect");
        }
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setUserName(user.getUsername());
        userResponseDto.setMessage("LoggedIn successful!.....");

        return userResponseDto;
    }


}
