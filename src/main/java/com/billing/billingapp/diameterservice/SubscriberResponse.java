package com.billing.billingapp.diameterservice;

import java.io.Serializable;

public class SubscriberResponse implements Serializable {

    private int resultCode;
    private int grantedUnits;
    private double balance;

    public SubscriberResponse() {}

    public int getResultCode() {
        return resultCode;
    }

    public void setResultCode(int resultCode) {
        this.resultCode = resultCode;
    }

    public int getGrantedUnits() {
        return grantedUnits;
    }

    public void setGrantedUnits(int grantedUnits) {
        this.grantedUnits = grantedUnits;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}