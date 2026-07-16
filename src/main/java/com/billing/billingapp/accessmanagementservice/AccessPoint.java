package com.billing.billingapp.accessmanagementservice;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "access_points")
public class AccessPoint {

    
    @Id
    private Long id;

    private String name;

    private String ipAddress;

    private String vendor;

    private String location;

    private String status;
}