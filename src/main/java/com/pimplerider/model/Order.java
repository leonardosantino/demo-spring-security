package com.pimplerider.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "Orders")
public class Order {
    @Id
    @GeneratedValue
    private Long id;

    private double total;

    @ManyToOne
    private Customer customer;
    @ManyToMany
    private List<Product> products;
}
