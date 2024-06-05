package com.pimplerider.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Cart {
    @Id
    @GeneratedValue
    private Long id;

    private double total;

    @OneToOne
    private Customer customer;
    @ManyToMany
    private List<Product> products;
}
