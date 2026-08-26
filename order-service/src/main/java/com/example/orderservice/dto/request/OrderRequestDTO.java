package com.example.orderservice.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequestDTO {

    @NotNull(message = "Customer ID không được để trống")
    private Long customerId;

    @NotNull(message = "Product ID không được để trống")
    private Long productId;

    @Min(value = 1, message = "Quantity phải lớn hơn 0")
    private Integer quantity;
}