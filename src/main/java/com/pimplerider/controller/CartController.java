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

    @GetMapping
    public List<Cart> listAll() {
        return cartService.findAll();
    }

    @PostMapping
    public Cart createCart(@RequestBody Cart cart) {
        return cartService.save(cart);
    }
}
