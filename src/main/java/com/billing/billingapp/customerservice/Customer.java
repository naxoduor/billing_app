package com.billing.billingapp.customerservice;

import com.billing.billingapp.commonlibrary.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "customers")
@Getter
@Setter
public class Customer extends BaseEntity {

    private String customerNumber;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private String customerType;
}