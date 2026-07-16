package com.billing.billingapp.accountservice;

import com.billing.billingapp.commonlibrary.BaseEntity;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class Account extends BaseEntity {

    private String accountNumber;

    private Long customerId;

    private BigDecimal balance;

    private BigDecimal creditLimit;

    private String paymentType;
}