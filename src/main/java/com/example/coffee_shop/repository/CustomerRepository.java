package com.example.coffee_shop.repository;
import com.example.coffee_shop.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.coffee_shop.model.Employee;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
