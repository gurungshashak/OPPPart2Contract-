package com.pluralsight;

import java.io.*;

public class DealershipFileManager {
    public static final String FILE_NAME = "src/main/resources/CarDealerShip.CSV";


    public static Dealership getDealership(){
        Dealership dealership = null;

        try {
            BufferedReader bufReader = new BufferedReader(new FileReader(FILE_NAME));
            String input;

            while ((input = bufReader.readLine()) != null) {
                String[] line = input.split("\\|");

                if (line.length > 3) {
                    dealership.addVehicle(new Vehicle(Integer.parseInt(line[0]), Integer.parseInt(line[1]),line[2],line[3],line[4],line[5], Integer.parseInt(line[6]),Double.parseDouble(line[7])));
                }else {
                    dealership = new Dealership(line[0],line[1],line[2]);
                }
            }

        }catch(IOException e){
            e.printStackTrace();
        }

        return dealership;
    }

    public static void SaveDealership(Dealership dealership){
        try {
            BufferedWriter bufWriter = new BufferedWriter(new FileWriter(FILE_NAME, false));
            bufWriter.write(String.format("%s|%s|s", dealership.getName(), dealership.getAddress(), dealership.getPhone()));
            bufWriter.newLine();

            for(Vehicle v : dealership.getAllVehicles()){
                bufWriter.write(String.format("%d|%d|%s|%s|%s|%s|%d|%.2f",
                        v.getVin(), v.getYear(), v.getMake(), v.getModel(), v.getType(), v.getColor(), v.getOdometer(), v.getPrice()));
            }

        }catch (IOException e){
            e.printStackTrace();
        }
   }


}

