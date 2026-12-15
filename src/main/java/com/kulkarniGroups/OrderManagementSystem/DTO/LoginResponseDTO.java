package com.kulkarniGroups.OrderManagementSystem.DTO;

import lombok.Data;

@Data
public class LoginResponseDTO {

    String jwt;
    Long userId;

}
