package com.pimplerider.service;

import com.pimplerider.model.entity.Seller;
import com.pimplerider.repository.SellerRepository;
import com.pimplerider.validation.EmailValidation;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SellerService {

    private final SellerRepository repository;
    private final EmailValidation emailValidation;

    public SellerService(SellerRepository repository) {
        this.repository = repository;
        this.emailValidation =  new EmailValidation(repository);
    }

    public Seller save(Seller seller) {
        emailValidation
                .existsByEmail(seller.getEmail());

        return repository.save(seller);
    }

    public Seller findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Seller> findAll() {
        return repository.findAll();
    }
}
