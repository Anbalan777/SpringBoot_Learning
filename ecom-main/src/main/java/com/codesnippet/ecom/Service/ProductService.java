
package com.codesnippet.ecom.Service;

import com.codesnippet.ecom.Entity.Product;
import com.codesnippet.ecom.Repository.ProductRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    // Manually creating the logger
    private static final Logger log =
            LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;

    // Constructor injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
        System.out.println("ProductService Created");
    }

    public Product addProduct(Product product) {
        log.info("Adding product in DB");

        boolean validation = validateProductName(product.getName());

        if (validation) {
            return productRepository.save(product);
        } else {
            throw new RuntimeException("Invalid Name Of Product");
        }
    }

    public Optional<Product> findById(Integer id) {
        return productRepository.findById(id);
    }

    public Optional<Product> findByName(String name) {
        return productRepository.findByName(name);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public void deleteProduct(Integer id) {
        productRepository.deleteById(id);
    }

    private boolean validateProductName(String name) {
        return name != null && !name.isEmpty();
    }

    // Demonstrating void method mocking
    public void updateProductStock(Integer productId, int quantity) {

        log.info("Updating stock for product with ID: {}", productId);

        Optional<Product> productOpt = productRepository.findById(productId);

        if (productOpt.isPresent()) {

            Product product = productOpt.get();

            int newStock = product.getStock() + quantity;
            product.setStock(newStock);

            log.info("New stock level for product {}: {}", productId, newStock);

            productRepository.save(product);

        } else {
            log.warn("Product with ID: {} not found", productId);
        }
    }
}
