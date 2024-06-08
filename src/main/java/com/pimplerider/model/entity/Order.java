package com.pimplerider.model.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Table(name = "Orders")
@Entity
public class Order {
    @Id
    @GeneratedValue
    private long id;


    @ManyToOne
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Customer customer;
    @ManyToMany
    private List<Product> products;
}
