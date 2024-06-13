package com.pimplerider.service;

import com.pimplerider.model.entity.Product;
import com.pimplerider.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repository;

    public Product save(Product product) {
        return repository.save(product);
    }

    public Product findById(long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Product not found"));
    }

    public List<Product> findBySellerId(long id) {
        return repository.findBySellerId(id);
    }

    public Page<Product> findAll(int page, int size) {
        return repository.findAll(PageRequest.of(page -1, size));
    }
}
