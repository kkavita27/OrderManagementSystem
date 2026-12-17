package com.kulkarniGroups.OrderManagementSystem.controller;


import com.kulkarniGroups.OrderManagementSystem.DTO.LoginRequestDTO;
import com.kulkarniGroups.OrderManagementSystem.DTO.LoginResponseDTO;
import com.kulkarniGroups.OrderManagementSystem.DTO.SignupResponseDTO;
import com.kulkarniGroups.OrderManagementSystem.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
/*
@RequestMapping("/auth")
is usually used at the class level and not method level to define a common base URL for all endpoints inside that controller.
Spring combines the class-level path with the method-level paths:

Annotation	Final URL
@RequestMapping("/auth") + @PostMapping("/login")	/auth/login
@RequestMapping("/auth") + @PostMapping("/register")	/auth/register
This is very common in Spring Security and JWT-based authentication applications.
 */
public class AuthController {


    private final AuthService authService;

    /*
    Creating a login end point here, cause the request is going to come from http rest api. So mapping would be /auth/login

     */

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){
        return ResponseEntity.ok(authService.login(loginRequestDTO));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDTO> signup(@RequestBody LoginRequestDTO signupResponseDTO){
        return ResponseEntity.ok(authService.signup(signupResponseDTO));
    }
}
