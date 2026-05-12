package com.udemycourse.springboot.lab11.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;

    @NotEmpty(message = "Username cannot be empty")
    @Column(columnDefinition = "varchar(30) not null unique")
    private String username;


    @NotEmpty(message = "Password cannot be empty")
    @Column(columnDefinition = "varchar(30) not null")
    private String password;


    @NotEmpty(message = "email cannot be empty")
    @Email(message = "Email must be valid")
    @Column(columnDefinition = "varchar(50) unique not null ")
    private String email;


    @NotNull(message = "Registration date cannot be null")
    private LocalDate registrationDate;


}
