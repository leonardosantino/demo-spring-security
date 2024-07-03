package com.pimplerider.controller;

import com.pimplerider.model.entity.Cart;
import com.pimplerider.service.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carts")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cart save(@RequestBody Cart cart) {
        return cartService.save(cart);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Cart findById(@PathVariable long id) {
        return cartService.findById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Cart> listAll() {
        return cartService.findAll();
    }
}
