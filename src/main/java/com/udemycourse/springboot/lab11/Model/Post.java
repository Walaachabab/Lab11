package com.udemycourse.springboot.lab11.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer postId;


    @NotNull(message = "Category ID cannot be null")
    @Column(columnDefinition = "int not null")
    private Integer categoryId;


    @NotEmpty(message = "Title cannot be empty")
    @Column(columnDefinition = "varchar(50) not null")
    private String title;


   @NotEmpty(message = "Content cannot be empty")
   @Column(columnDefinition = "varchar(255) not null")
    private String content;



    @NotNull(message = "User ID cannot be null")
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @NotNull(message = "Publish date cannot be null")
    private LocalDate publishDate;



}
