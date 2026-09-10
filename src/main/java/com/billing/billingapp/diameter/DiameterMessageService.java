package com.billing.billingapp.diameter;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DiameterMessageService {
    private final DiameterMessageRepository repository;

    public DiameterMessageService(
            DiameterMessageRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void save(DiameterMessageEntity message) {
        repository.save(message);
    }
}