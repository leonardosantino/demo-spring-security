package com.pimplerider.service;

import com.pimplerider.model.Product;
import com.pimplerider.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repository;

    public Product save(Product product) {
        return repository.save(product);
    }

    public Product findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Product not found"));
    }

    public List<Product> findBySellerId(Long id) {
        return repository.findBySellerId(id);
    }

    public List<Product> findAll() {
        return repository.findAll();
    }


    public Product decreaseQuantity(Long id, int quantity) {
        Product product = findById(id);

        product.setQuantity(product.getQuantity() - quantity);

        return save(product);
    }
}
