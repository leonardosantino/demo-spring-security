package com.pimplerider.service;

import com.pimplerider.model.entity.Seller;
import com.pimplerider.repository.SellerRepository;
import com.pimplerider.security.PasswordEncoder;
import com.pimplerider.validation.EmailValidation;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SellerService {

    private final SellerRepository repository;
    private final EmailValidation emailValidation;
    private final PasswordEncoder encoder;

    public SellerService(SellerRepository repository) {
        this.repository = repository;
        this.emailValidation =  new EmailValidation(repository);
        this.encoder = new PasswordEncoder();
    }

    public Seller save(Seller seller) {
        emailValidation.existsByEmail(seller.getEmail());
        seller.setPassword(encoder.encode(seller.getPassword()));

        return repository.save(seller);
    }

    public Seller findById(long id) {
        return repository.findById(id).orElseThrow(()->new EntityNotFoundException("Seller not found"));
    }

    public List<Seller> findAll() {
        return repository.findAll();
    }
}
