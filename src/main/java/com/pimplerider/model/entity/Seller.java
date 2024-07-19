package com.pimplerider.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Data
@Entity
@ToString
@EqualsAndHashCode(callSuper = false)
public class Seller extends User {
    @Id
    @GeneratedValue
    private long id;
    private String name;
    private String cnpj;

    @OneToMany
    private List<Address> addresses;
}



