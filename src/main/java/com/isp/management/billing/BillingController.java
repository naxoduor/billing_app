package com.isp.management.billing;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    private final SubscriptionService service;

    public BillingController(SubscriptionService service) {
        this.service = service;
    }

    @GetMapping("/subscriptions")
    public List<Subscription> getSubscriptions() {
        return service.getAll();
    }

    @GetMapping("/customers/{customerId}")
    public List<Subscription> getCustomerSubscriptions(
            @PathVariable Long customerId) {

        return service.getCustomerSubscriptions(customerId);
    }

    @PostMapping("/customers/{customerId}/subscriptions")
    public Subscription create(
            @PathVariable Long customerId,
            @RequestBody Subscription subscription) {

        return service.create(customerId, subscription);
    }

    @PatchMapping("/subscriptions/{id}/status")
    public Subscription updateStatus(
            @PathVariable Long id,
            @RequestParam Subscription.SubscriptionStatus status) {

        return service.updateStatus(id, status);
    }

    @PostMapping("/subscriptions/expire")
    public int expireSubscriptions() {
        return service.expireSubscriptions();
    }
}