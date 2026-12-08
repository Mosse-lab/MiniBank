package com.minibank.account;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AccountProperties
{
    @Value("${account.default-amount}")
    private int defaultAmount;
    @Value("${account.transfer-commission}")
    private double transferCommission;

    public int getDefaultAmount() {
        return defaultAmount;
    }

    public double getTransferCommission() {
        return transferCommission;
    }

    @PostConstruct
    public void dataVerification() {
        if(!Double.isFinite(transferCommission)) {
            throw new IllegalArgumentException("Invalid account settings");
        }
        if(defaultAmount < 0 || transferCommission < 0 || transferCommission > 1) {
            throw new IllegalArgumentException("Invalid account settings");
        }
    }
}
