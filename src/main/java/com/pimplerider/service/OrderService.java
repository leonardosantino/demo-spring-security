package com.pimplerider.service;

import com.pimplerider.model.entity.Order;
import com.pimplerider.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order save(Order order) {
        return repository.save(order);
    }

    public List<Order> findByCustomerId(long id) {
        return repository.findByCustomerId(id);
    }
}
