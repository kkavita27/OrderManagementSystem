package com.kulkarniGroups.OrderManagementSystem.security;
import com.kulkarniGroups.OrderManagementSystem.entity.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
//import org.springframework.security.core.userdetails.User;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class AuthUtil {

    @Value("${security.jwt.secret}")
    private String jwtSecretKey;

    private SecretKey getSecretKey(){
        //This will convert the key into hmacSha key.. why ?? to generate token?
        //hmacShaKeyFor - this is an algorithm
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateAccessToken(User user)
    {
        //Using user object, will fetch the user details payload.
        //Jwts is used to create token with given information input
        return Jwts.builder()
                .subject(user.getUsername())
                .claim("userId", user.getId())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 2000*60*10))
                .signWith(getSecretKey())
                .compact();


    }


}
