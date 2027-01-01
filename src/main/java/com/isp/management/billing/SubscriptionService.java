package com.isp.management.billing;

import com.isp.management.customers.Customer;
import com.isp.management.customers.CustomerService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class SubscriptionService {

    private final SubscriptionRepository repository;
    private final CustomerService customerService;

    public SubscriptionService(
            SubscriptionRepository repository,
            CustomerService customerService) {
        this.repository = repository;
        this.customerService = customerService;
    }

    public List<Subscription> getAll() {
        return repository.findAll();
    }

    public List<Subscription> getCustomerSubscriptions(
            Long customerId) {
        return repository.findByCustomerId(customerId);
    }

    @Transactional
    public Subscription create(
            Long customerId,
            Subscription subscription) {

        Customer customer =
                customerService.findById(customerId);

        if (customer.getStatus() !=
                Customer.CustomerStatus.ACTIVE) {
            throw new IllegalStateException(
                    "Customer is not active"
            );
        }

        if (subscription.getMonthlyPrice() == null ||
                subscription.getMonthlyPrice().signum() < 0) {
            throw new IllegalArgumentException(
                    "Invalid monthly price"
            );
        }

        subscription.setCustomer(customer);

        if (subscription.getStartDate() == null) {
            subscription.setStartDate(LocalDate.now());
        }

        if (subscription.getExpiryDate() == null) {
            subscription.setExpiryDate(
                    subscription.getStartDate().plusMonths(1)
            );
        }

        return repository.save(subscription);
    }

    @Transactional
    public Subscription updateStatus(
            Long id,
            Subscription.SubscriptionStatus status) {

        Subscription subscription =
                repository.findById(id)
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Subscription not found"
                                )
                        );

        subscription.setStatus(status);

        return repository.save(subscription);
    }

    @Transactional
    public int expireSubscriptions() {

        List<Subscription> active =
                repository.findByStatus(
                        Subscription.SubscriptionStatus.ACTIVE
                );

        int count = 0;

        for (Subscription subscription : active) {

            if (subscription.getExpiryDate() != null &&
                    subscription.getExpiryDate()
                            .isBefore(LocalDate.now())) {

                subscription.setStatus(
                        Subscription.SubscriptionStatus.EXPIRED
                );

                count++;
            }
        }

        repository.saveAll(active);

        return count;
    }
}