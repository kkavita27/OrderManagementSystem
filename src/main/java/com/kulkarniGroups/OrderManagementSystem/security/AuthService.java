package com.kulkarniGroups.OrderManagementSystem.security;
import com.kulkarniGroups.OrderManagementSystem.DTO.SignupResponseDTO;
import com.kulkarniGroups.OrderManagementSystem.entity.User;

import com.kulkarniGroups.OrderManagementSystem.DTO.LoginRequestDTO;
import com.kulkarniGroups.OrderManagementSystem.DTO.LoginResponseDTO;
import com.kulkarniGroups.OrderManagementSystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
//import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
@RequiredArgsConstructor
public class AuthService {
    /*
    AuthService is for:
   - AuthenticationManager for login.
   - AuthUtil for JWT generation.
   - UserRepository for database operations
     */

    //spring security built in class.
    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {


        //AuthenticationManager will authenticate the user on the basis fo line 21.
        Authentication authentication = authenticationManager.authenticate(
                //built in - UsernamePasswordAuthenticationToken
                new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword())
        );

        /*
        There are many authenticators through which Authentication Manager goes through.So auth mgr will go to DAOAuthenticationProvider and it will
        route to userDetailsService.
        - AuthenticationManager – coordinates authentication.
        - AuthenticationProvider – performs the actual authentication.
        - UserDetailsService – fetches user information.
        - PasswordEncoder – validates the password.

         */
        //Once the valid authentication is done, convert it to user object
        User user = (User) authentication.getPrincipal();
        //from this user information object, will create a token, using jjwt dependencies. This will be sent to LoginResponseDTO

        //if you are a valid user, then token will be generated for you.
        String token = authUtil.generateAccessToken(user);

        return  new LoginResponseDTO(token, user.getId());

    }

      public SignupResponseDTO signup(LoginRequestDTO signupResponseDTO)
      { // sign up method will create a object and store it into a db
          User user = userRepository.findByUsername(signupResponseDTO.getUsername()).orElse(null);

          if(user!=null) throw new IllegalArgumentException("User already exists!!");

          user = userRepository.save(User.builder()
                  .username(signupResponseDTO.getUsername())
                  .password(passwordEncoder.encode(signupResponseDTO.getPassword()))
                  .build());
          return new SignupResponseDTO(user.getId(), user.getUsername());

      }
}
