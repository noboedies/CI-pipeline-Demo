package com.tausif.entities;

import lombok.*;
import org.springframework.context.annotation.Configuration;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Configuration
public class User {

    private Long id;
    private String name;
    private int age;
    private byte[] profile;
}
