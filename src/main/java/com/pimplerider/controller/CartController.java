package com.pimplerider.controller;

import com.pimplerider.model.entity.Cart;
import com.pimplerider.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carts")
public class CartController {
    @Autowired
    private CartService cartService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cart save(@RequestBody Cart cart) {
        return cartService.save(cart);
    }

    @GetMapping("/{id}")
    public Cart findById(@PathVariable long id) {
        return cartService.findById(id);
    }

    @GetMapping
    public List<Cart> listAll() {
        return cartService.findAll();
    }
}
