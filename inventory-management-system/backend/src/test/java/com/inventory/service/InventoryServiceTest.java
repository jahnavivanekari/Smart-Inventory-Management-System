package com.inventory.service;

import com.inventory.dto.StockMovementRequest;
import com.inventory.entity.Inventory;
import com.inventory.entity.Product;
import com.inventory.exception.InsufficientStockException;
import com.inventory.repository.InventoryRepository;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.StockTransactionRepository;
import com.inventory.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock private InventoryRepository inventoryRepository;
    @Mock private ProductRepository productRepository;
    @Mock private StockTransactionRepository transactionRepository;
    @Mock private UserRepository userRepository;

    @InjectMocks private InventoryService inventoryService;

    @Test
    void stockOutThrowsWhenQuantityExceedsAvailable() {
        Product p = new Product("Mouse", "SKU-1", "desc", new BigDecimal("500.00"), null);
        Inventory inv = new Inventory(p, 5, 2);
        when(inventoryRepository.findByProductId(1L)).thenReturn(Optional.of(inv));

        assertThrows(InsufficientStockException.class,
                () -> inventoryService.stockOut(new StockMovementRequest(1L, 10, "Sale"), "admin"));
    }

    @Test
    void stockInIncreasesQuantity() {
        Product p = new Product("Mouse", "SKU-1", "desc", new BigDecimal("500.00"), null);
        Inventory inv = new Inventory(p, 5, 2);
        when(inventoryRepository.findByProductId(1L)).thenReturn(Optional.of(inv));
        when(inventoryRepository.save(any())).thenAnswer(i -> i.getArgument(0));
        when(userRepository.findByUsername("admin")).thenReturn(Optional.empty());

        var res = inventoryService.stockIn(new StockMovementRequest(1L, 7, "Restock"), "admin");
        assertEquals(12, res.quantity());
    }
}
