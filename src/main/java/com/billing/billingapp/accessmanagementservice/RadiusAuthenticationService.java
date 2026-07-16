package com.billing.billingapp.accessmanagementservice;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RadiusAuthenticationService {

    private final SubscriberRepository repository;

    public boolean authenticate(
            String username,
            String password) {

        SubscriberAccount account =
                repository.findByUsername(username);

        if(account == null) {
            return false;
        }

        return PasswordUtils.verify(
                password,
                account.getPasswordHash());
    }
}