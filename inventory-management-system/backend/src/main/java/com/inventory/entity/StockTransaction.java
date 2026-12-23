package com.inventory.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "stock_transactions")
public class StockTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User performedBy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type;

    @Column(nullable = false)
    private Integer quantity;

    private String notes;

    @Column(nullable = false)
    private Instant createdAt;

    public StockTransaction() {}

    public StockTransaction(Product product, User performedBy, TransactionType type, Integer quantity, String notes) {
        this.product = product;
        this.performedBy = performedBy;
        this.type = type;
        this.quantity = quantity;
        this.notes = notes;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public Product getProduct() { return product; }
    public User getPerformedBy() { return performedBy; }
    public TransactionType getType() { return type; }
    public Integer getQuantity() { return quantity; }
    public String getNotes() { return notes; }
    public Instant getCreatedAt() { return createdAt; }
}
