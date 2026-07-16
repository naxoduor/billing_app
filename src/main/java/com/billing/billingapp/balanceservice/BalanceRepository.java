package com.billing.billingapp.balanceservice;

public interface BalanceRepository {
    BalanceBucket findByAccountNumber(String account);

    void save(BalanceBucket balance);
}
