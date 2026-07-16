package com.billing.billingapp.balanceservice;

import com.billing.billingapp.commonlibrary.BaseEntity;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class BalanceBucket extends BaseEntity {

    private String accountNumber;

    private BigDecimal monetaryBalance;

    private Long voiceSeconds;

    private Long smsCount;

    private Long dataBytes;
}