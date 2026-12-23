package com.inventory.service;

import com.inventory.dto.DashboardSummaryResponse;
import com.inventory.dto.ProductResponse;
import com.inventory.dto.StockMovementRequest;
import com.inventory.dto.TransactionResponse;
import com.inventory.entity.Inventory;
import com.inventory.entity.StockTransaction;
import com.inventory.entity.TransactionType;
import com.inventory.entity.User;
import com.inventory.exception.InsufficientStockException;
import com.inventory.exception.ResourceNotFoundException;
import com.inventory.repository.InventoryRepository;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.StockTransactionRepository;
import com.inventory.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;
    private final StockTransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public InventoryService(InventoryRepository inventoryRepository,
                            ProductRepository productRepository,
                            StockTransactionRepository transactionRepository,
                            UserRepository userRepository) {
        this.inventoryRepository = inventoryRepository;
        this.productRepository = productRepository;
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ProductResponse stockIn(StockMovementRequest req, String username) {
        Inventory inv = getInventoryByProduct(req.productId());
        inv.setQuantity(inv.getQuantity() + req.quantity());
        inventoryRepository.save(inv);

        recordTransaction(inv, username, TransactionType.STOCK_IN, req.quantity(), req.notes());
        return ProductService.toResponse(inv.getProduct(), inv);
    }

    @Transactional
    public ProductResponse stockOut(StockMovementRequest req, String username) {
        Inventory inv = getInventoryByProduct(req.productId());
        if (inv.getQuantity() < req.quantity()) {
            throw new InsufficientStockException(
                    "Insufficient stock for SKU " + inv.getProduct().getSku() +
                    ". Available: " + inv.getQuantity() + ", Requested: " + req.quantity()
            );
        }
        inv.setQuantity(inv.getQuantity() - req.quantity());
        inventoryRepository.save(inv);

        recordTransaction(inv, username, TransactionType.STOCK_OUT, req.quantity(), req.notes());
        return ProductService.toResponse(inv.getProduct(), inv);
    }

    public List<ProductResponse> getLowStockProducts() {
        return inventoryRepository.findLowStockItems().stream()
                .map(i -> ProductService.toResponse(i.getProduct(), i))
                .toList();
    }

    public List<TransactionResponse> getTransactions() {
        return transactionRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(this::toTransactionResponse)
                .toList();
    }

    public DashboardSummaryResponse getDashboardSummary() {
        List<ProductResponse> lowStock = getLowStockProducts();
        List<TransactionResponse> recent = transactionRepository.findTop20ByOrderByCreatedAtDesc()
                .stream()
                .map(this::toTransactionResponse)
                .toList();

        return new DashboardSummaryResponse(
                productRepository.count(),
                inventoryRepository.sumTotalQuantity(),
                lowStock.size(),
                lowStock,
                recent
        );
    }

    private Inventory getInventoryByProduct(Long productId) {
        return inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found for product: " + productId));
    }

    private void recordTransaction(Inventory inv, String username, TransactionType type, int qty, String notes) {
        User user = username == null ? null : userRepository.findByUsername(username).orElse(null);
        transactionRepository.save(new StockTransaction(inv.getProduct(), user, type, qty, notes));
    }

    private TransactionResponse toTransactionResponse(StockTransaction tx) {
        return new TransactionResponse(
                tx.getId(),
                tx.getProduct().getId(),
                tx.getProduct().getName(),
                tx.getProduct().getSku(),
                tx.getType().name(),
                tx.getQuantity(),
                tx.getPerformedBy() != null ? tx.getPerformedBy().getUsername() : "system",
                tx.getNotes(),
                tx.getCreatedAt()
        );
    }
}
