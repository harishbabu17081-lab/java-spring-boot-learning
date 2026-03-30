package com.basics.basics.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.basics.basics.model.Customer;
import com.basics.basics.repository.CustomerRepository;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    public Page<Customer> getAll(Pageable pageable) {
        return customerRepository.findAll(pageable);
    }

    public Customer getById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public Optional<Customer> getByEmail(String email) {
        return customerRepository.findByEmail(email);
    }

    public Customer update(Long id, Customer updatedCustomer) {

        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        if (updatedCustomer.getEmail() != null) {
            Optional<Customer> customerWithEmail = customerRepository.findByEmail(updatedCustomer.getEmail());

            if (customerWithEmail.isPresent()) {
                throw new RuntimeException("Email already exists");
            }
            existingCustomer.setEmail(updatedCustomer.getEmail());
        }

        if (updatedCustomer.getName() != null) {
            existingCustomer.setName(updatedCustomer.getName());
        }

        if (updatedCustomer.getPhone() != null) {
            existingCustomer.setPhone(updatedCustomer.getPhone());
        }

        if (updatedCustomer.getProfile() != null) {
            existingCustomer.setProfile(updatedCustomer.getProfile());
        }

        return customerRepository.save(existingCustomer);
    }

    public void delete(Long id) {
        customerRepository.deleteById(id);
    }
}
