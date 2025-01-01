package com.pimplerider.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@EqualsAndHashCode(callSuper = false)
public class Customer extends User {
    @Id
    @GeneratedValue
    private long id;
    private String name;
    private LocalDateTime dateOfBirth;

    @OneToMany
    private List<Address> addresses;
}
