package com.inventory.dto;

import java.time.Instant;

public record TransactionResponse(
    Long id,
    Long productId,
    String productName,
    String productSku,
    String type,
    Integer quantity,
    String performedBy,
    String notes,
    Instant createdAt
) {}
