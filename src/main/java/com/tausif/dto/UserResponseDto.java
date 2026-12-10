package com.tausif.dto;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserResponseDto {
    private String name;
    private int age;
    private String email;
    private byte[] profile;
    private String role;
}
