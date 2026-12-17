package com.kulkarniGroups.OrderManagementSystem.entity;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "app_users")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User implements UserDetails
{
    /* When you want DAO authentication to use this current user entity and fetch info from here, then implement userDetails.
    DaoAuthenticationProvider internally uses UserDetails

     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(unique = true)
    private String username;
    private String password;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }
}
