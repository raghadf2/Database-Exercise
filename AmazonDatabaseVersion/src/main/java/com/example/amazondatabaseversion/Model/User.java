package com.example.amazondatabaseversion.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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

    @NotEmpty(message = "User Name must not be empty")
    @Size(min=5,max = 15,message = "User name have to be more than 5 length long")
    @Column(columnDefinition = "varchar(15) not null")
    private String userName;

    @NotEmpty(message = "Password must not be empty")
    @Size(min=6,message = "Password have to be more than 6 length long")
    @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*[0-9])[a-zA-Z0-9]+$")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;

    @NotEmpty(message = "Email must not be empty")
    @Email
    @Column(columnDefinition = "varchar(100) not null unique")
    private String email;

    @NotEmpty(message = "Role must not be empty")
    @Pattern(regexp = "^(?i)(admin|customer)$")
    @Column(columnDefinition = "varchar(10) not null")
    private String role;

    @NotNull(message = "Balance must not be empty")
    @Positive(message = "Balance must be positive")
    @Column(nullable = false)
    private Double balance;
}
