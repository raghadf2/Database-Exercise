package com.example.amazondatabaseversion.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name must not be empty")
    @Size(min=3, max = 15,message = "Name have to be more than 3 length long")
    @Column(columnDefinition = "varchar(15) not null")
    private String name;

    @NotNull(message = "Price must not be empty")
    @Positive(message = "Price most be positive")
    @Column(nullable = false)
    private Double price;

    @NotNull(message = "Category ID must not be empty")
    @Column(nullable = false)
    private Integer categoryId;
}
