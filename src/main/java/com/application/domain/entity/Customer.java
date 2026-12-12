package com.application.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@EqualsAndHashCode(callSuper = false)
public class Customer extends User {
    private String name;
    private LocalDateTime dateOfBirth;

    @OneToMany(mappedBy = "customer")
    private List<Address> addresses;
}
