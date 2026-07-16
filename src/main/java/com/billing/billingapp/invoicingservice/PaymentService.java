package com.billing.billingapp.invoicingservice;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final AccountRepository accountRepository;

    public void postPayment(
            String accountNumber,
            BigDecimal amount) {

        Account account =
                accountRepository
                        .findByAccountNumber(
                                accountNumber);

        account.setBalance(
                account.getBalance()
                        .subtract(amount));

        accountRepository.save(account);
    }
}