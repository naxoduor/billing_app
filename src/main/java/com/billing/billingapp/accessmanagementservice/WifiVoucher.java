package com.billing.billingapp.accessmanagementservice;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "wifi_vouchers")
public class WifiVoucher {

    @Id
    private String code;

    private Integer validityHours;

    private Long quotaMb;

    private boolean redeemed;
}