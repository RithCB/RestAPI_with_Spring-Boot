package com.example.coffee_shop.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.coffee_shop.model.Employee;
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
