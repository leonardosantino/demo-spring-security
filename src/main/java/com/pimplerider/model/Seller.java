package com.pimplerider.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Seller {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String email;
}
