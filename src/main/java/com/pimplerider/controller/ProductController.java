package com.pimplerider.controller;

import com.pimplerider.model.entity.Product;
import com.pimplerider.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService service;

    @PostMapping
    public Product save(@RequestBody Product product) {
        return service.save(product);
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable long id) {
        return service.findById(id);
    }

    @GetMapping("/seller/{id}")
    public List<Product> findBySellerId(@PathVariable long id) {
        return service.findBySellerId(id);
    }

    @GetMapping
    public Page<Product> findAll(@RequestParam int page, @RequestParam int size) {
        return service.findAll(page, size);
    }
}
