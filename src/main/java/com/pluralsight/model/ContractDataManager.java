package com.pluralsight.model;

import com.pluralsight.Vehicle;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ContractDataManager {
    public void saveContract(Contract contract) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("src/main/resources/ContractFileManager.csv", true))) {
            Vehicle v = contract.getVehicle();

            if(contract instanceof SalesContract sale) {
                bw.write(String.format("SALE|%s|%s|%s|%d|%d|%s|%s|%s|%s|%d|%.2f|%.2f|%.2f|%.2f|%s|%.2f%n",
                        sale.getDate(), sale.getCustomerName(), sale.getCustomerEmail(), v.getVin(), v.getYear(),
                        v.getMake(), v.getModel(), v.getType(), v.getColor(), v.getOdometer(), v.getPrice(),
                        v.getYear() * 0.05, 100, (v.getPrice() < 10000 ? 295.0 : 495.0), sale.getTotalPrice(),
                        sale.getFinanceOption() ? "yes" : "no", sale.getMonthlyPayment()));
            }else if(contract instanceof LeaseContract lease) {
                double price = v.getPrice();

                bw.write(String.format("LEASE|%s|%s|%s|%d|%d|%s|%s|%s|%s|%d|%.2f|%.2f|%.2f|%.2f|%.2f%n",
                        lease.getDate(), lease.getCustomerName(), lease.getCustomerEmail(), v.getVin(), v.getYear(),
                        v.getMake(), v.getModel(), v.getType(), v.getColor(), v.getOdometer(), v.getPrice(),
                        v.getYear() * 0.05, 100, (v.getPrice() < 10000 ? 295.0 : 495.0), lease.getTotalPrice(), lease.getMonthlyPayment()));

            }

        }catch(IOException e) {
            e.printStackTrace();
            System.out.println("Error saving contract data");
        }
    }
}
