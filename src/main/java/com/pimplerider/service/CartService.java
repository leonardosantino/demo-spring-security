package com.pimplerider.service;

import com.pimplerider.model.entity.Cart;
import com.pimplerider.repository.CartRepository;
import org.springframework.stereotype.Service;

@Service
public class CartService {
    private final CartRepository repository;

    public CartService(CartRepository repository) {
        this.repository = repository;
    }

    public Cart save(Cart cart) {
        return repository.save(cart);
    }

    public Cart findByCustomerId(long id) {
        return repository.findByCustomerId(id);
    }
}
