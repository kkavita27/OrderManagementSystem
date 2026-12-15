package com.kulkarniGroups.OrderManagementSystem.security;

import com.kulkarniGroups.OrderManagementSystem.DTO.LoginRequestDTO;
import com.kulkarniGroups.OrderManagementSystem.DTO.LoginResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {


        //AuthenticationManager will authenticate on the basis fo line 21.
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword())
        );


    }
}
