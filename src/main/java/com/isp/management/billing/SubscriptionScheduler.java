package com.isp.management.billing;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SubscriptionScheduler {

    private final SubscriptionService service;

    public SubscriptionScheduler(SubscriptionService service) {
        this.service = service;
    }

    @Scheduled(cron = "0 0 0 * * *")
    public void expireSubscriptions() {
        int expired = service.expireSubscriptions();

        System.out.println(
                "Expired subscriptions: " + expired
        );
    }
}