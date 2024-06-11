package com.pimplerider.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
@ToString
public class Seller extends User {
    @Id
    @GeneratedValue
    private long id;
    private String name;
    private String document;
    private String address;

}
