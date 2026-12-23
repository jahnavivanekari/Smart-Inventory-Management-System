package com.inventory.service;

import com.inventory.dto.SupplierRequest;
import com.inventory.entity.Product;
import com.inventory.entity.Supplier;
import com.inventory.exception.DuplicateResourceException;
import com.inventory.exception.ResourceNotFoundException;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;
    private final ProductRepository productRepository;

    public SupplierService(SupplierRepository supplierRepository, ProductRepository productRepository) {
        this.supplierRepository = supplierRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Supplier create(SupplierRequest request) {
        if (supplierRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Supplier email already exists: " + request.email());
        }
        return supplierRepository.save(new Supplier(
                request.name(), request.email(), request.phone(), request.address()
        ));
    }

    public List<Supplier> findAll() {
        return supplierRepository.findAll();
    }

    public Supplier findById(Long id) {
        return supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found: " + id));
    }

    public List<Product> findProductsBySupplier(Long supplierId) {
        findById(supplierId);
        return productRepository.findBySupplierId(supplierId);
    }
}
