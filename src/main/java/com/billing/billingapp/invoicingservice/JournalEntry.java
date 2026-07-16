package com.billing.billingapp.invoicingservice;

import com.billing.billingapp.commonlibrary.BaseEntity;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class JournalEntry extends BaseEntity {

    private String accountCode;

    private BigDecimal debit;

    private BigDecimal credit;

    private String description;
}