package com.billing.billingapp.ratingservice;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import productcatalogservice.TariffPlan;

@Service
@RequiredArgsConstructor
public class RatingEngine {

    private final TariffRepository tariffRepository;

    public BigDecimal rate(
            UsageEvent event) {

        TariffPlan tariff =
                tariffRepository.findActivePlan(
                        event.getAccountNumber());

        return switch(event.getEventType()) {

            case "VOICE" ->
                    tariff.getVoiceRate()
                            .multiply(
                                    BigDecimal.valueOf(
                                            event.getUsage()));

            case "SMS" ->
                    tariff.getSmsRate()
                            .multiply(
                                    BigDecimal.valueOf(
                                            event.getUsage()));

            case "DATA" ->
                    tariff.getDataRate()
                            .multiply(
                                    BigDecimal.valueOf(
                                            event.getUsage()));

            default -> BigDecimal.ZERO;
        };
    }
}
