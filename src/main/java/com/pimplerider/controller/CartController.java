package com.pimplerider.controller;

import com.pimplerider.model.Cart;
import com.pimplerider.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carts")
public class CartController {
    @Autowired
    private CartService cartService;

    @PostMapping
    public Cart save(@RequestBody Cart cart) {
        return cartService.save(cart);
    }

    @PatchMapping
    public Cart update(@RequestBody Cart cart) {
        return cartService.update(cart);
    }

    @GetMapping
    public List<Cart> listAll() {
        return cartService.findAll();
    }
}
