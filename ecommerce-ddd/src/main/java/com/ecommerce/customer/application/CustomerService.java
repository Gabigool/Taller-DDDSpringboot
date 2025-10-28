package com.ecommerce.customer.application;

import com.ecommerce.customer.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CustomerService {
    private final CustomerRepository customerRepository;
    
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    
    public Customer createCustomer(String name, String email) {
        Email emailVO = Email.of(email);
        
        // Check if email already exists
        if (customerRepository.findByEmail(emailVO).isPresent()) {
            throw new IllegalArgumentException("Email already exists");
        }
        
        Customer customer = Customer.create(name, emailVO);
        return customerRepository.save(customer);
    }
    
    public Customer getCustomer(String customerId) {
        return customerRepository.findById(CustomerId.of(customerId))
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
    }
}
