package com.billing.billingapp.invoicingservice;

import com.billing.billingapp.commonlibrary.BaseEntity;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class Payment extends BaseEntity {

    private String accountNumber;

    private BigDecimal amount;

    private String reference;
}