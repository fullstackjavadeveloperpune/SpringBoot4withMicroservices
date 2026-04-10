package com.fullstack.service;

import com.fullstack.entity.Product;
import com.fullstack.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService implements IProductService {

    private final ProductRepository productRepository;

    @Override
    public Product save(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Optional<Product> findById(long productId) {
        return Optional.of(productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product Id Does Not Exist")));
    }
}
