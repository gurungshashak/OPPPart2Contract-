package com.pluralsight;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Dealership {
    private String name,address, phone;
    private ArrayList<Vehicle> inventory;

    public  Dealership(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.inventory = new ArrayList<>();
    }

    public String getName() {
        return name;
    }
    public String getAddress() {
        return address;
    }
    public String getPhone() {
        return phone;
    }

    //adding and removing vehicle
    public void addVehicle(Vehicle v){
        this.inventory.add(v);
    }
    public void removeVehicle(Vehicle v){
        this.inventory.remove(v);
    }

    //getting all vehicle
    public ArrayList<Vehicle> getAllVehicles(){
        return this.inventory;
    }

    //get vehicle by min or max price
    public ArrayList<Vehicle> getVehiclesByPrice(double min, double max){
        ArrayList<Vehicle> matches = new ArrayList<>();
        for(Vehicle v: inventory){
            if(v.getPrice()>=min && v.getPrice()<=max){
                matches.add(v);
            }
        }
        return matches;
    }

    // get vehicle by Model
    public ArrayList<Vehicle> getVehiclesByMakeModel(String make, String model){
        ArrayList<Vehicle> matches = new ArrayList<>();
        for(Vehicle v: inventory){
            if(v.getMake().equalsIgnoreCase(make) && v.getMake().equalsIgnoreCase(model)){
                matches.add(v);
            }
        }
        return matches;
    }

    //get vehicle by year
    public ArrayList<Vehicle> getVehiclesByYear(int min, int max){
        ArrayList<Vehicle> matches = new ArrayList<>();
        for(Vehicle v: inventory){
            if(v.getYear()>=min && v.getYear()<=max){
                matches.add(v);
            }
        }
        return matches;
    }

    //get vehicle by color
    public ArrayList<Vehicle> getVehiclesByColor(String color ){
       ArrayList<Vehicle> matches = new ArrayList<>();
       for(Vehicle v: inventory){
           if(v.getColor().equalsIgnoreCase(color)){
               matches.add(v);
           }
       }
       return matches;
    }

    //get vehicle by Mileage
    public ArrayList<Vehicle> getVehiclesByMileage(int min, int max){
       ArrayList<Vehicle> matches = new ArrayList<>();
       for(Vehicle v: inventory){
           if(v.getOdometer()>=min && v.getOdometer()<=max){
               matches.add(v);
           }
       }
       return matches;
    }

    //get vehicle by Type
    public  ArrayList<Vehicle> getVehiclesByType(String type){
        ArrayList<Vehicle> matches = new ArrayList<>();
        for(Vehicle v: inventory){
            if(v.getType().equalsIgnoreCase(type)){
                matches.add(v);
            }
        }
        return matches;
    }


    public Vehicle getVin(int vin) {
        return inventory.get(vin);
    }
}
