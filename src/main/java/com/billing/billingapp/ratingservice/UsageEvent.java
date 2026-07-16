package com.billing.billingapp.ratingservice;

import balanceservice.BalanceBucket;
import balanceservice.BalanceRepository;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Getter
@Setter
public class UsageEvent {

    private String accountNumber;

    private String eventType;

    private long usage;
}