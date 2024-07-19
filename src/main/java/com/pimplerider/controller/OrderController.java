package com.pimplerider.controller;

import com.pimplerider.model.entity.Order;
import com.pimplerider.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }


    @PostMapping
    public Order save(@RequestBody Order order) {
        return orderService.save(order);
    }


    @GetMapping("/customer/{id}")
    public List<Order> findByCustomerId(@PathVariable long id) {
        return orderService.findByCustomerId(id);
    }
}
