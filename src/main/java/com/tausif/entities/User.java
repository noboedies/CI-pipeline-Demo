package com.tausif.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Data
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int age;
    private String password;
    private String email;
    @Column(columnDefinition = "longblob", nullable = true)
    private byte[] profile;
    private String role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
