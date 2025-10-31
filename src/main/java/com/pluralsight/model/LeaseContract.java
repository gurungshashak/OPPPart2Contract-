package com.pluralsight.model;

import com.pluralsight.Vehicle;

public class LeaseContract extends Contract {
    private final double expectedEndingValue = .05;
    private final double leaseFeeRate = .07;
    private final double rate = .04 / 12;
    private final double leaseMonths = 36;

    private double endingValue;
    private double leaseFee;

    public LeaseContract(String date, String customerName, String customerEmail, Vehicle vehicle) {
        super(date, customerName, customerEmail, vehicle);
        this.endingValue = vehicle.getPrice() * expectedEndingValue;
        this.leaseFee = vehicle.getPrice() * leaseFeeRate;
    }

    public double getLeaseFee() {
        return leaseFee;
    }
    public void setLeaseFee(double leaseFee) {
        this.leaseFee = leaseFee;
    }
    public double getEndingValue() {
        return endingValue;
    }
    public void setEndingValue(double endingValue) {
        this.endingValue = endingValue;
    }

    @Override
    public double getTotalPrice() {
        return endingValue + leaseFee;
    }

    @Override
    public double getMonthlyPayment() {
        double total = getTotalPrice();

        return (total * rate) / (1 - Math.pow(1 + rate, leaseMonths));
    }
}
