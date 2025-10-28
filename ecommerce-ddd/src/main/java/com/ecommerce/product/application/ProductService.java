package com.ecommerce.product.application;

import com.ecommerce.product.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class ProductService {
    private final ProductRepository productRepository;
    
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    public Product createProduct(String name, String description, BigDecimal price, int stockQuantity) {
        Money priceVO = Money.usd(price);
        Product product = Product.create(name, description, priceVO, stockQuantity);
        return productRepository.save(product);
    }
    
    public Product getProduct(String productId) {
        return productRepository.findById(ProductId.of(productId))
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
    }
    
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}
