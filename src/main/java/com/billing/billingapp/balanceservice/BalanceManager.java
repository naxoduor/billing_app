package com.billing.billingapp.balanceservice;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional
public class BalanceManager {

    private final BalanceRepository repository;

    public void debit(
            String account,
            BigDecimal amount) {

        BalanceBucket balance =
                repository.findByAccountNumber(account);

        if(balance.getMonetaryBalance()
                .compareTo(amount) < 0) {

            throw new RuntimeException(
                    "Insufficient balance");
        }

        balance.setMonetaryBalance(
                balance.getMonetaryBalance()
                        .subtract(amount));

        repository.save(balance);
    }
}