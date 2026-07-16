package com.billing.billingapp.accessmanagementservice;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "internet_packages")
public class InternetPackage {

    @Id
    private Long id;

    private String name;

    private Integer speedMbps;

    private Long quotaMb;

    private BigDecimal monthlyPrice;
}