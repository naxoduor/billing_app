package com.billing.billingapp.invoicingservice;

import com.billing.billingapp.commonlibrary.BaseEntity;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Invoice extends BaseEntity {

    private String invoiceNumber;

    private String accountNumber;

    private BigDecimal totalAmount;

    private LocalDate dueDate;
}