package com.udemycourse.springboot.lab10.Model;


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
public class JobPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "Title cannot be empty")
    @Size(min = 5, message = "Title length must be more than 4 characters")
    @Column(columnDefinition = "varchar(40) not null")
    private String title;


    @NotEmpty(message = "Description cannot be empty")
    @Column(columnDefinition = "varchar(255) not null")
    private String description;


    @NotEmpty(message = "Location cannot be empty")
    @Column(columnDefinition = "varchar(40) not null")
    private String location;



    @NotNull(message = "Salary cannot be null")
    @PositiveOrZero(message = "Salary must be non-negative")
    @Column(columnDefinition = "double not null")
    private Double salary;


    @NotNull(message = "Posting date cannot be null")
    private LocalDate postingDate;


}
