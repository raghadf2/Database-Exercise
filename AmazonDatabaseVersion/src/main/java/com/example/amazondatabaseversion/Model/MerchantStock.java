package com.example.amazondatabaseversion.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MerchantStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Product ID must not be empty")
    @Column(nullable = false)
    private Integer productId;

    @NotNull(message = "Merchant ID must not be empty")
    @Column(nullable = false)
    private Integer  merchantId;

    @NotNull(message = "Stock must not be empty")
    @Min(value = 10, message = "Stock must be at least 10")
    @Column(nullable = false)
    private Integer stock;
}
