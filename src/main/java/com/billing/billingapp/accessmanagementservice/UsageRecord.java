package com.billing.billingapp.accessmanagementservice;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "usage_records")
public class UsageRecord {

    @Id
    @GeneratedValue
    private Long id;

    private Long customerId;

    private Long uploadBytes;

    private Long downloadBytes;

    private Instant sessionStart;

    private Instant sessionEnd;
}