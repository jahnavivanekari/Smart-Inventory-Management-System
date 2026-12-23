package com.inventory.service;

import com.inventory.dto.ProductRequest;
import com.inventory.dto.ProductResponse;
import com.inventory.entity.Inventory;
import com.inventory.entity.Product;
import com.inventory.entity.Supplier;
import com.inventory.exception.DuplicateResourceException;
import com.inventory.exception.ResourceNotFoundException;
import com.inventory.repository.InventoryRepository;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    private final SupplierRepository supplierRepository;

    public ProductService(ProductRepository productRepository,
                          InventoryRepository inventoryRepository,
                          SupplierRepository supplierRepository) {
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
        this.supplierRepository = supplierRepository;
    }

    @Transactional
    public ProductResponse create(ProductRequest req) {
        if (productRepository.existsBySku(req.sku())) {
            throw new DuplicateResourceException("Duplicate SKU: " + req.sku());
        }
        Supplier supplier = resolveSupplier(req.supplierId());
        Product product = productRepository.save(
                new Product(req.name(), req.sku(), req.description(), req.price(), supplier)
        );
        Inventory inventory = inventoryRepository.save(
                new Inventory(product, req.quantity(), req.minThreshold())
        );
        return toResponse(product, inventory);
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream()
                .map(p -> toResponse(p, inventoryRepository.findByProductId(p.getId()).orElse(null)))
                .toList();
    }

    public ProductResponse findById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        Inventory inv = inventoryRepository.findByProductId(id).orElse(null);
        return toResponse(product, inv);
    }

    @Transactional
    public ProductResponse update(Long id, ProductRequest req) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));

        if (!product.getSku().equals(req.sku()) && productRepository.existsBySku(req.sku())) {
            throw new DuplicateResourceException("Duplicate SKU: " + req.sku());
        }

        product.setName(req.name());
        product.setSku(req.sku());
        product.setDescription(req.description());
        product.setPrice(req.price());
        product.setSupplier(resolveSupplier(req.supplierId()));
        productRepository.save(product);

        Inventory inv = inventoryRepository.findByProductId(id)
                .orElseGet(() -> new Inventory(product, req.quantity(), req.minThreshold()));
        inv.setQuantity(req.quantity());
        inv.setMinThreshold(req.minThreshold());
        inventoryRepository.save(inv);

        return toResponse(product, inv);
    }

    @Transactional
    public void delete(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        inventoryRepository.findByProductId(id).ifPresent(inventoryRepository::delete);
        productRepository.delete(product);
    }

    public List<ProductResponse> search(String query) {
        String term = query == null ? "" : query.trim();
        return productRepository.findByNameContainingIgnoreCaseOrSkuContainingIgnoreCase(term, term)
                .stream()
                .map(p -> toResponse(p, inventoryRepository.findByProductId(p.getId()).orElse(null)))
                .toList();
    }

    private Supplier resolveSupplier(Long supplierId) {
        if (supplierId == null) return null;
        return supplierRepository.findById(supplierId)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found: " + supplierId));
    }

    public static ProductResponse toResponse(Product p, Inventory inv) {
        int qty = inv != null ? inv.getQuantity() : 0;
        int min = inv != null ? inv.getMinThreshold() : 0;
        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getSku(),
                p.getDescription(),
                p.getPrice(),
                p.getSupplier() != null ? p.getSupplier().getId() : null,
                p.getSupplier() != null ? p.getSupplier().getName() : null,
                qty,
                min,
                qty < min
        );
    }
}
