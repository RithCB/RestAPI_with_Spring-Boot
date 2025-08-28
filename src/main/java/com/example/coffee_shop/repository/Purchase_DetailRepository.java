package com.example.coffee_shop.repository;

import com.example.coffee_shop.model.Purchase_Detail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Purchase_DetailRepository extends JpaRepository<Purchase_Detail, Long> {
}
