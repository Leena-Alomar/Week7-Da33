package com.example.user_system.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "The name cannot be empty")
    @Size(min=5,message = "the name must be more than 5")
    @Column(columnDefinition = "varchar(15) not null")
    private String name;
    @NotEmpty(message = "The username cannot be empty")
    @Size(min=5,message = "the username must be more than 5")
    @Column(columnDefinition = "varchar(15) not null unique")
    private String username;
    @NotEmpty(message = "The password cannot be empty")
    @Column(columnDefinition = "varchar(10) not null")
    private String password;
    @NotEmpty(message = "The email cannot be empty")
    @Size(min=5,message = "the email must be more than 5")
    @Column(columnDefinition = "varchar(30) not null unique")
    private String email;
    @NotEmpty(message = "The name cannot be empty")
    @Pattern(regexp = "^(user|admin)$")
    @Column(columnDefinition = "varchar(5) not null")
    private String role;
    @NotNull(message = "The name cannot be null")
    @Column(columnDefinition = "int not null")
    private Integer age;
}
