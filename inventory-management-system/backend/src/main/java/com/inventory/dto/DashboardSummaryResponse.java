package com.inventory.dto;

import java.util.List;

public record DashboardSummaryResponse(
    long totalProducts,
    long totalInventoryUnits,
    long lowStockCount,
    List<ProductResponse> lowStockProducts,
    List<TransactionResponse> recentTransactions
) {}
