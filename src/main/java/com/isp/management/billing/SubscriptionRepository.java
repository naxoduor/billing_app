package com.isp.management.billing;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SubscriptionRepository
        extends JpaRepository<Subscription, Long> {

    List<Subscription> findByCustomerId(Long customerId);

    List<Subscription> findByStatus(
            Subscription.SubscriptionStatus status
    );

    long countByStatus(
            Subscription.SubscriptionStatus status
    );
}