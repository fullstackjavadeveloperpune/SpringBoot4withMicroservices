package com.fullstack.service;

import com.fullstack.entity.Product;

import java.util.Optional;

public interface IProductService {

    Product save(Product product);

    Optional<Product> findById(long productId);
}
