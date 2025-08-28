package com.example.coffee_shop.repository;

import com.example.coffee_shop.model.Receive_Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Receive_PurchaseRepository extends JpaRepository<Receive_Purchase, Integer> {
}
