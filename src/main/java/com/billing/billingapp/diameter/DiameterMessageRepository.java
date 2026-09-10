package com.billing.billingapp.diameter;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DiameterMessageRepository
        extends JpaRepository<DiameterMessageEntity, Long> {
}