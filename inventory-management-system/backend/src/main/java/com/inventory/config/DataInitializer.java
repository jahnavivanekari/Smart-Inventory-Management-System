package com.inventory.config;

import com.inventory.entity.*;
import com.inventory.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedDatabase(UserRepository userRepo,
                                   SupplierRepository supplierRepo,
                                   ProductRepository productRepo,
                                   InventoryRepository inventoryRepo,
                                   StockTransactionRepository txRepo,
                                   PasswordEncoder passwordEncoder) {
        return args -> {
            User admin = userRepo.findByUsername("admin").orElseGet(() ->
                    userRepo.save(new User("admin", passwordEncoder.encode("admin123"), "Admin User", Role.ADMIN)));
            userRepo.findByUsername("staff").orElseGet(() ->
                    userRepo.save(new User("staff", passwordEncoder.encode("staff123"), "Inventory Staff", Role.STAFF)));

            if (productRepo.count() > 0) return;

            Supplier s1 = supplierRepo.save(new Supplier("Apex Electronics", "sales@apexelectronics.com", "+91-9876543210", "Hyderabad"));
            Supplier s2 = supplierRepo.save(new Supplier("Global Peripherals", "orders@globalperipherals.com", "+91-9123456780", "Bengaluru"));

            Product p1 = productRepo.save(new Product("Wireless Mouse", "SKU-1001", "Ergonomic 2.4GHz mouse", new BigDecimal("799.00"), s1));
            Product p2 = productRepo.save(new Product("Mechanical Keyboard", "SKU-1002", "RGB compact keyboard", new BigDecimal("3499.00"), s1));
            Product p3 = productRepo.save(new Product("USB-C Hub", "SKU-1003", "7-in-1 aluminum hub", new BigDecimal("1899.00"), s2));

            inventoryRepo.save(new Inventory(p1, 45, 10));
            inventoryRepo.save(new Inventory(p2, 6, 10)); // low stock
            inventoryRepo.save(new Inventory(p3, 3, 8));  // low stock

            txRepo.save(new StockTransaction(p1, admin, TransactionType.STOCK_IN, 45, "Initial stock"));
            txRepo.save(new StockTransaction(p2, admin, TransactionType.STOCK_IN, 6, "Initial stock"));
            txRepo.save(new StockTransaction(p3, admin, TransactionType.STOCK_IN, 3, "Initial stock"));
        };
    }
}
