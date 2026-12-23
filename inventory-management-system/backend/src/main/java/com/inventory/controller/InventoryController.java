package com.inventory.controller;

import com.inventory.dto.ProductResponse;
import com.inventory.dto.StockMovementRequest;
import com.inventory.dto.TransactionResponse;
import com.inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/stock-in")
    public ProductResponse stockIn(@Valid @RequestBody StockMovementRequest request, Authentication auth) {
        return inventoryService.stockIn(request, auth != null ? auth.getName() : null);
    }

    @PostMapping("/stock-out")
    public ProductResponse stockOut(@Valid @RequestBody StockMovementRequest request, Authentication auth) {
        return inventoryService.stockOut(request, auth != null ? auth.getName() : null);
    }

    @GetMapping("/low-stock")
    public List<ProductResponse> lowStock() {
        return inventoryService.getLowStockProducts();
    }

    @GetMapping("/transactions")
    public List<TransactionResponse> transactions() {
        return inventoryService.getTransactions();
    }
}
