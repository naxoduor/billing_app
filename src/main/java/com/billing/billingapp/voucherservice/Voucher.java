package com.billing.billingapp.voucherservice;

import com.billing.billingapp.commonlibrary.BaseEntity;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class Voucher extends BaseEntity {

    private String serialNumber;

    private String pin;

    private BigDecimal value;

    private boolean redeemed;
}