package com.example.coffee_shop.repository;
import com.example.coffee_shop.model.Payment;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment,Long> {}


