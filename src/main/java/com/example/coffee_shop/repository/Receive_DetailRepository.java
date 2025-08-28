package com.example.coffee_shop.repository;

import com.example.coffee_shop.model.Receive_Detail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Receive_DetailRepository extends JpaRepository<Receive_Detail, Long> {
}
