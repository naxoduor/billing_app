package com.isp.management.billing;

import com.isp.management.customers.Customer;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "isp_subscriptions")
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Column(nullable = false)
    private String packageName;

    private Integer downloadMbps;

    private Integer uploadMbps;

    @Column(precision = 12, scale = 2)
    private BigDecimal monthlyPrice;

    private LocalDate startDate;

    private LocalDate expiryDate;

    @Enumerated(EnumType.STRING)
    private SubscriptionStatus status =
            SubscriptionStatus.ACTIVE;

    private LocalDateTime createdAt = LocalDateTime.now();

    public enum SubscriptionStatus {
        ACTIVE, EXPIRED, SUSPENDED, CANCELLED
    }

    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public Integer getDownloadMbps() {
        return downloadMbps;
    }

    public void setDownloadMbps(Integer downloadMbps) {
        this.downloadMbps = downloadMbps;
    }

    public Integer getUploadMbps() {
        return uploadMbps;
    }

    public void setUploadMbps(Integer uploadMbps) {
        this.uploadMbps = uploadMbps;
    }

    public BigDecimal getMonthlyPrice() {
        return monthlyPrice;
    }

    public void setMonthlyPrice(BigDecimal monthlyPrice) {
        this.monthlyPrice = monthlyPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public SubscriptionStatus getStatus() {
        return status;
    }

    public void setStatus(SubscriptionStatus status) {
        this.status = status;
    }
}