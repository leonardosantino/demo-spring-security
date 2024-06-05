package com.pimplerider.service;

import com.pimplerider.model.Order;
import com.pimplerider.model.Product;
import com.pimplerider.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository repository;

    @Autowired
    private ProductService productService;

    public List<Order> findAll() {
        return repository.findAll();
    }

    public Order save(Order order) {
        for (Product product : order.getProducts()) {
            productService.decreaseQuantity(product.getId(), 1);
        }
        return repository.save(order);
    }
}
