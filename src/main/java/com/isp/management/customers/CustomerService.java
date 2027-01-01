package com.isp.management.customers;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<Customer> findAll() {
        return repository.findAll();
    }

    public Customer findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Customer not found: " + id
                        )
                );
    }

    @Transactional
    public Customer create(Customer customer) {

        if (repository.findByUsername(
                customer.getUsername()).isPresent()) {
            throw new IllegalArgumentException(
                    "Username already exists"
            );
        }

        if (repository.findByEmail(
                customer.getEmail()).isPresent()) {
            throw new IllegalArgumentException(
                    "Email already exists"
            );
        }

        return repository.save(customer);
    }

    @Transactional
    public Customer updateStatus(
            Long id,
            Customer.CustomerStatus status) {

        Customer customer = findById(id);
        customer.setStatus(status);

        return repository.save(customer);
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }
}