package com.udemycourse.springboot.lab10.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 5 , message = "Name must be more than 4 characters.")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Name must contain only characters")
    @Column(columnDefinition = "varchar(30) not null")
    private String name;

    @NotEmpty(message = "email cannot be empty")
    @Email(message = "Email must be valid")
    @Column(columnDefinition = "varchar(50) unique not null ")
    private String email;


   @NotEmpty(message = "Password cannot be empty")
   @Column(columnDefinition = "varchar(30) not null")
   private String password;


   @NotNull(message = "Age cannot be null")
   @Min(value = 22 , message = "Age must be mor than 21")
   @Max(value = 65 , message = "Age must be less than 65")
   @Positive(message = "Age must be a positive number")
   @Column(columnDefinition = "int not null")
   private Integer age;

   @NotEmpty(message = "Role cannot be empty")
   @Column(columnDefinition = "varchar(20) not null")
   @Pattern(regexp = "^(JOB_SEEKER|EMPLOYER)$", message = "Role must be either JOB_SEEKER or EMPLOYER only")
   private String role;

}
