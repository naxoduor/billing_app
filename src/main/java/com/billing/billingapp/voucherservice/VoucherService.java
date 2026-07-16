package com.billing.billingapp.voucherservice;

import com.billing.billingapp.balanceservice.BalanceBucket;
import com.billing.billingapp.balanceservice.BalanceRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class VoucherService {

    private final VoucherRepository voucherRepository;

    private final BalanceRepository balanceRepository;

    public void redeem(
            String pin,
            String accountNumber) {

        Voucher voucher =
                voucherRepository.findByPin(pin)
                        .orElseThrow();

        if(voucher.isRedeemed()) {

            throw new RuntimeException(
                    "Voucher already redeemed");
        }

        BalanceBucket balance =
                balanceRepository
                        .findByAccountNumber(accountNumber);

        balance.setMonetaryBalance(
                balance.getMonetaryBalance()
                        .add(voucher.getValue()));

        voucher.setRedeemed(true);

        voucherRepository.save(voucher);

        balanceRepository.save(balance);
    }
}