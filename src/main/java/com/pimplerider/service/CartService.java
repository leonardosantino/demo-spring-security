package com.pimplerider.service;

import com.pimplerider.model.entity.Cart;
import com.pimplerider.repository.CartRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    private final CartRepository repository;

    public CartService(CartRepository repository) {
        this.repository = repository;
    }

    public Cart save(Cart cart) {
        return repository.save(cart);
    }

    public Cart findById(long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Cart not found"));
    }

    public List<Cart> findAll() {
        return repository.findAll();
    }
}
