package com.example.Bill_generate.Service;

import com.example.Bill_generate.Model.Product;
import com.example.Bill_generate.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public Product addProduct(Product product)
    {
        return productRepository.save(product);
    }

}
