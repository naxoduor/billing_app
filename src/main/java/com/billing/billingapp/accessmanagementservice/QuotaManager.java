package com.billing.billingapp.accessmanagementservice;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuotaManager {

    private final QuotaRepository repository;

    public boolean allowUsage(
            Long customerId,
            long bytes) {

        Quota quota =
                repository.findByCustomerId(customerId);

        if(quota.getRemainingBytes() < bytes) {
            return false;
        }

        quota.setRemainingBytes(
                quota.getRemainingBytes() - bytes);

        repository.save(quota);

        return true;
    }
}