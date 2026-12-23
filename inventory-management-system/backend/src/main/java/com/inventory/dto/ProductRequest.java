package com.inventory.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(
    @NotBlank(message = "Product name is required") String name,
    @NotBlank(message = "SKU is required") String sku,
    String description,
    @NotNull @DecimalMin(value = "0.01", message = "Price must be greater than 0") BigDecimal price,
    Long supplierId,
    @NotNull @Min(value = 0, message = "Quantity cannot be negative") Integer quantity,
    @NotNull @Min(value = 0, message = "Min threshold cannot be negative") Integer minThreshold
) {}
