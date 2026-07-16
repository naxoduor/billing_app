package com.billing.billingapp.accessmanagementservice;

public interface SubscriberRepository {
    SubscriberAccount findByUsername(String username);
}
