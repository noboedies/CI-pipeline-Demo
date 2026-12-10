package com.tausif.dto;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class CreateUserDto {
    private String name;
    private int age;
    private String password;
    private String email;
    private byte[] profile;
    private String role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
