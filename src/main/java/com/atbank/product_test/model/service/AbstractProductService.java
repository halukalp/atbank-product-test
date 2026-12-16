package com.atbank.product_test.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import com.atbank.product_test.model.entity.Product;
import com.atbank.product_test.model.repository.ProductRepository;

import java.util.List;

public abstract class AbstractProductService implements EntityService<Product, Integer>
{
    @Autowired
    protected ProductRepository productRepository;

    // ************2 (buradan->ProductService)
    public abstract List<Product> findAllByOrderByPriceDesc();

    // SELECT * FROM PRODUCTS WHERE PRICE >= ?;
    public abstract List<Product> findByPriceGreaterThanEqual(Double price);

    // SELECT * FROM PRODUCTS WHERE PRICE < ?;
    public abstract List<Product> findByPriceLessThan(Double price);

}
