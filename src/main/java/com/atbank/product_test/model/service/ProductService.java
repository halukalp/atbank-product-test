package com.atbank.product_test.model.service;

import com.atbank.product_test.utility.Util;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import com.atbank.product_test.model.entity.Product;

import java.util.List;

@Service
public class ProductService extends AbstractProductService
{
    // ************3 (buradan->ProductController)
    @Override
    public List<Product> findAllByOrderByPriceDesc()
    {
        try
        {
            return productRepository.findAllByOrderByPriceDesc();
        }
        catch (Exception e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }

    @Override
    public List<Product> findByPriceGreaterThanEqual(Double price)
    {
        try
        {
            return productRepository.findByPriceGreaterThanEqual(price);
        }
        catch (Exception e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }

    @Override
    public List<Product> findByPriceLessThan(Double price)
    {
        try
        {
            return productRepository.findByPriceLessThan(price);
        }
        catch (Exception e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }

    @Override
    public Product findByID(Integer id)
    {
        try
        {
            return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product is not found"));
        }
        catch (IllegalArgumentException | NullPointerException  e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }

    @Override
    public void deleteByID(Integer id)
    {
        try
        {
            productRepository.deleteById(id);
        }
        catch (IllegalArgumentException e)
        {
            Util.showGeneralExceptionInfo(e);
        }
    }

    @Override
    public List<Product> getAll()
    {
        return productRepository.findAll();
    }

    @Override
    public Product save(Product product)
    {
        try
        {
            return productRepository.save(product);
        }
        catch (IllegalArgumentException | OptimisticLockingFailureException e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }
}
