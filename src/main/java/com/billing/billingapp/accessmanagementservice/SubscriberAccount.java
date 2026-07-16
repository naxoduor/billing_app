package com.billing.billingapp.accessmanagementservice;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "subscriber_accounts")
public class SubscriberAccount {

    @Id
    private Long id;

    private String username;

    private String passwordHash;

    private String macAddress;

    private String status;

    private Long packageId;
}