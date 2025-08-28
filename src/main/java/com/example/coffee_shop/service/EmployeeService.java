package com.example.coffee_shop.service;
import com.example.coffee_shop.model.Employee;
import com.example.coffee_shop.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;

    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long employeeId) {
        return employeeRepository.findById(employeeId);
    }
    public Employee createEmployee(Employee employee){
        return  employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee employeeDetail) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    employee.setFirstName(employeeDetail.getFirstName());
                    employee.setLastName(employeeDetail.getLastName());
                    employee.setGender(employeeDetail.getGender());
                    employee.setPosition(employeeDetail.getPosition());
                    employee.setAddress(employeeDetail.getAddress());
                    employee.setPhone(employeeDetail.getPhone());
                    return employeeRepository.save(employee);

                })
                .orElseThrow(() -> new RuntimeException("Employee not found"));

    }
    public void deleteEmployee(Long employeeId) {
        employeeRepository.deleteById(employeeId);
    }
}
