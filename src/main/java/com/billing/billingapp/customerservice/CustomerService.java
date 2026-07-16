package com.billing.billingapp.customerservice;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;

    public Customer create(Customer customer) {
        return repository.save(customer);
    }

    public Customer get(String customerNumber) {
        return repository.findByCustomerNumber(customerNumber)
                .orElseThrow();
    }
}