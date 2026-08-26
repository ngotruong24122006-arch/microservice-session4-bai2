package com.example.productservice.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductRequestDTO {

    @NotBlank(message = "Name không được để trống")
    private String name;

    @Min(value = 1, message = "Price phải lớn hơn 0")
    private BigDecimal price;

    @Min(value = 0, message = "Stock quantity không được âm")
    private Integer stockQuantity;
}
