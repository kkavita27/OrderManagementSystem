package com.kulkarniGroups.OrderManagementSystem.DTO;

import lombok.Data;

@Data
/*
@Data is equivalent to:
@Getter
@Setter
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor

A DTO (Data Transfer Object) is usually just a container for data.
When Spring receives a request, Spring needs setters to populate the fields, and your code often needs getters to read them.
@Data generates all of that automatically.

 */
public class LoginRequestDTO {

    private String username;
    private String password;

}
