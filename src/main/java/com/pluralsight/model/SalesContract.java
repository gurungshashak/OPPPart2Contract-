package com.pluralsight.model;

import com.pluralsight.Vehicle;

public class SalesContract extends Contract {
    private final double salesTax = .05;
    private final double recordingFee = 100;

    private double processingFee;
    private boolean financeOption;

    public SalesContract(String date, String customerName, String customerEmail, Vehicle vehicle, boolean financeOption) {
        super(date, customerName, customerEmail, vehicle);
        this.financeOption = financeOption;
        this.processingFee = vehicle.getPrice() < 10000 ? 295 : 495;
    }

    public boolean getFinanceOption() {
        return financeOption;
    }


    @Override
    public double getTotalPrice() {
        double basePrice = getVehicle().getPrice();
        double salesTax = basePrice * this.salesTax;
        return basePrice + salesTax + recordingFee + processingFee;
    }

    @Override
    public double getMonthlyPayment() {
        if (!financeOption) {
            return 0;
        }

        double totalPrice = getTotalPrice();
        double interestRate;
        int month;

        if(getVehicle().getPrice() >= 10000){
            interestRate = 0.0425 / 12;
            month = 48;
        }else {
            interestRate = 0.0525 / 12;
            month = 24;
        }
        return (totalPrice * interestRate) / (1 - Math.pow(1 + interestRate, month));
    }
}


