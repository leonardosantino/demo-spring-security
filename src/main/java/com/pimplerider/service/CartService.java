package com.pimplerider.service;

import com.pimplerider.model.Cart;
import com.pimplerider.model.Product;
import com.pimplerider.repository.CartRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    @Autowired
    private CartRepository repository;

    public Cart save(Cart cart) {

       cart.setTotal(cart.getProducts().stream().mapToDouble(Product::getPrice).sum());

        return repository.save(cart);
    }

    public Cart findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Cart not found"));
    }

    public List<Cart> findAll() {
        return repository.findAll();
    }
}
