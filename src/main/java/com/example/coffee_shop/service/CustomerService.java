package com.example.coffee_shop.service;

import com.example.coffee_shop.model.Customer;
import com.example.coffee_shop.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class CustomerService {
    public final CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }
    public Customer updateCustomer(Long id, Customer customerDetail) {
        return customerRepository.findById(id)
                .map(customer ->  {
                    customer.setFirstName(customerDetail.getFirstName());
                    customer.setLastName(customerDetail.getLastName());
                    customer.setGender(customerDetail.getGender());
                    customer.setAddress(customerDetail.getAddress());
                    customer.setPhone(customerDetail.getPhone());
                    customer.setAddress(customerDetail.getAddress());
                    return  customerRepository.save(customer);

                })
                .orElseThrow(() -> new RuntimeException("Customer not found"));


    }
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
}
