package com.billing.billingapp.voucherservice;

import java.lang.ScopedValue;

public interface VoucherRepository {
    void save(Voucher voucher);

    ScopedValue<Object> findByPin(String pin);
}
