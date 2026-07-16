package com.billing.billingapp.invoicingservice;


import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final ChargeRepository chargeRepository;

    private final InvoiceRepository invoiceRepository;

    public Invoice generate(
            String accountNumber) {

        BigDecimal total =
                chargeRepository.sumCharges(
                        accountNumber);

        Invoice invoice = new Invoice();

        invoice.setInvoiceNumber(
                UUID.randomUUID().toString());

        invoice.setAccountNumber(
                accountNumber);

        invoice.setTotalAmount(total);

        invoice.setDueDate(
                LocalDate.now().plusDays(30));

        return invoiceRepository.save(invoice);
    }
}
