package com.atbank.product_test.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.atbank.product_test.model.entity.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer>
{
    // ************1 (buradan->AbstractProductService)
    // Select * from products order by price desc;
    List<Product> findAllByOrderByPriceDesc();

    // SELECT * FROM PRODUCTS WHERE PRICE >= ?;
    List<Product> findByPriceGreaterThanEqual(Double price);

    // SELECT * FROM PRODUCTS WHERE PRICE < ?;
    List<Product> findByPriceLessThan(Double price);
}
