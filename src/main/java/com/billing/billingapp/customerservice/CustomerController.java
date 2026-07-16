package com.billing.billingapp.customerservice;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @PostMapping
    public Customer create(
            @RequestBody Customer customer) {

        return service.create(customer);
    }

    @GetMapping("/{number}")
    public Customer get(
            @PathVariable String number) {

        return service.get(number);
    }
}