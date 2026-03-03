package com.jumbotail.shipping.repository;

import com.jumbotail.shipping.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SellerRepository extends JpaRepository<Seller, Long> {
}
