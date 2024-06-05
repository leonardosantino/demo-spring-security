package com.pimplerider.controller;

import com.pimplerider.dto.request.QuantityRequest;
import com.pimplerider.model.Product;
import com.pimplerider.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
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
    public Product findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/seller/{id}")
    public List<Product> findBySellerId(@PathVariable Long id) {
        return service.findBySellerId(id);
    }

    @GetMapping
    public List<Product> listAll() {
        return service.findAll();
    }

    @PutMapping("/{id}/quantity")
    public Product decreaseQuantity(@PathVariable Long id, @RequestBody QuantityRequest request) {
       return service.decreaseQuantity(id, request.getQuantity());
    }

}
