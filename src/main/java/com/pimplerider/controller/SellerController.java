package com.pimplerider.controller;

import com.pimplerider.model.entity.Seller;
import com.pimplerider.service.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sellers")
public class SellerController {
    @Autowired
    private SellerService sellerService;

    @PostMapping
    public Seller save(@RequestBody Seller seller) {
        return sellerService.save(seller);
    }

    @GetMapping("/{id}")
    public Seller findById(@PathVariable Long id) {
        return sellerService.findById(id);
    }

    @GetMapping
    public List<Seller> listAll() {
        return sellerService.findAll();
    }
}
