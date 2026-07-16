package com.billing.billingapp.invoicingservice;

public interface JournalRepository {
    void save(JournalEntry debit);
}
