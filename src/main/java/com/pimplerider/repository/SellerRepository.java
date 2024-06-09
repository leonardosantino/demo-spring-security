package com.pimplerider.repository;

import com.pimplerider.model.entity.Seller;
import com.pimplerider.validation.EmailRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SellerRepository extends JpaRepository<Seller, Long>, EmailRepository {
}
