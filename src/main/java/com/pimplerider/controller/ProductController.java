package com.pimplerider.controller;

import com.pimplerider.model.entity.Product;
import com.pimplerider.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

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
