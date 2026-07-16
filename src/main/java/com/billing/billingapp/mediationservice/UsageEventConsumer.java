package com.billing.billingapp.mediationservice;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import com.billing.billingapp.ratingservice.UsageEvent;

@Component
@RequiredArgsConstructor
public class UsageEventConsumer {

    private final OnlineChargingService charging;

    @KafkaListener(
            topics = "usage-events")
    public void process(
            UsageEvent event) {

        charging.charge(event);
    }
}
