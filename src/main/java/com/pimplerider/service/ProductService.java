package com.pimplerider.service;

import com.pimplerider.model.entity.Product;
import com.pimplerider.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product save(Product product) {
        return repository.save(product);
    }


    public Page<Product> findBySellerId(long id, int page, int size) {
        return repository.findBySellerId(id, PageRequest.of(page, size));
    }

    public Page<Product> findAll(int page, int size) {
        return repository.findAll(PageRequest.of(page - 1, size));
    }

    void delete(long id) {
        repository.deleteById(id);
    }
}
