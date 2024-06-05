package com.pimplerider.service;

import com.pimplerider.model.Seller;
import com.pimplerider.repository.SellerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SellerService {
    @Autowired
    private SellerRepository repository;

    public Seller save(Seller seller) {
        return repository.save(seller);
    }

    public Seller findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Seller> findAll() {
        return repository.findAll();
    }
}
