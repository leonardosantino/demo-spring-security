package com.pimplerider.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@Entity
@EqualsAndHashCode(callSuper = false)
public class Customer extends User {
    @Id
    @GeneratedValue
    private long id;
    private String name;
    private String lastName;
    private String birthDate;
    private String cpf;

    @OneToMany
    private List<Address> addresses;
}
