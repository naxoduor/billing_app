package com.billing.billingapp.invoicingservice;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class GeneralLedgerService {

    private final JournalRepository repository;

    public void postRecharge(
            BigDecimal amount) {

        JournalEntry debit =
                new JournalEntry();

        debit.setAccountCode("1000");

        debit.setDebit(amount);

        repository.save(debit);

        JournalEntry credit =
                new JournalEntry();

        credit.setAccountCode("4000");

        credit.setCredit(amount);

        repository.save(credit);
    }
}