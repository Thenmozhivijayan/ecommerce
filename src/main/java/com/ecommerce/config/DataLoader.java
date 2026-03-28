package com.ecommerce.config;

import com.ecommerce.model.Product;
import com.ecommerce.model.User;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public DataLoader(UserRepository userRepository, ProductRepository productRepository) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Load sample data only if database is empty
        if (userRepository.count() == 0) {
            loadUsers();
        }
        if (productRepository.count() == 0) {
            loadProducts();
        }
    }

    private void loadUsers() {
        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@ecommerce.com");
        admin.setPassword("admin123"); // In production, use password encoder
        admin.setRole("ADMIN");
        userRepository.save(admin);

        User user = new User();
        user.setUsername("john_doe");
        user.setEmail("john@example.com");
        user.setPassword("user123"); // In production, use password encoder
        user.setRole("USER");
        userRepository.save(user);

        System.out.println("Sample users loaded!");
    }

    private void loadProducts() {
        productRepository.save(new Product(null, "Laptop", "High-performance laptop with 16GB RAM", 899.99, 50, "Electronics", null, null));
        productRepository.save(new Product(null, "Smartphone", "Latest 5G smartphone with 128GB storage", 699.99, 100, "Electronics", null, null));
        productRepository.save(new Product(null, "Headphones", "Wireless noise-cancelling headphones", 199.99, 200, "Electronics", null, null));
        productRepository.save(new Product(null, "T-Shirt", "Cotton casual t-shirt", 19.99, 500, "Clothing", null, null));
        productRepository.save(new Product(null, "Jeans", "Denim jeans for men", 49.99, 300, "Clothing", null, null));
        productRepository.save(new Product(null, "Running Shoes", "Comfortable running shoes", 79.99, 150, "Footwear", null, null));
        productRepository.save(new Product(null, "Backpack", "Durable travel backpack", 39.99, 250, "Accessories", null, null));
        productRepository.save(new Product(null, "Watch", "Stylish analog watch", 149.99, 80, "Accessories", null, null));

        System.out.println("Sample products loaded!");
    }
}
