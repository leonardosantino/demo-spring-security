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
        return repository.save(cart);
    }

    public Cart update(Cart cart) {
        Cart c = repository.findById(cart.getId()).orElseThrow(() -> new EntityNotFoundException("Cart not found"));

        double total = cart.getProducts().stream().mapToDouble(Product::getPrice).sum();

        c.setProducts(cart.getProducts());
        c.setTotal(total);

        return repository.save(c);
    }

    public Cart findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Cart> findAll() {
        return repository.findAll();
    }
}
