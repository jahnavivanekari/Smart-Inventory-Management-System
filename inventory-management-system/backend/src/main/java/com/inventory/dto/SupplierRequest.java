package com.inventory.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record SupplierRequest(
    @NotBlank(message = "Supplier name is required") String name,
    @Email @NotBlank(message = "Valid email is required") String email,
    String phone,
    String address
) {}
