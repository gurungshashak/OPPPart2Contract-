package com.pluralsight;

import com.pluralsight.model.Contract;
import com.pluralsight.model.ContractDataManager;
import com.pluralsight.model.LeaseContract;
import com.pluralsight.model.SalesContract;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

 public class UserInterface {


   static Scanner scanner = new Scanner(System.in);
    private Dealership dealership;
    private final DealershipFileManager fileManager = new DealershipFileManager();
    private final ContractDataManager DataManager = new ContractDataManager();

    private void file(){
        dealership = DealershipFileManager.getDealership();
    }



   public void displayMenu(){
    System.out.println("\n||||| Welcome To My Dealership ||||||");
      System.out.println("=====================================");
    System.out.println("1 - Find vehicles within a price range");
       System.out.println("2 - Find vehicles by make / model");
      System.out.println("3 - Find vehicles by year range");
        System.out.println("4 - Find vehicles by color");
        System.out.println("5 - Find vehicles by mileage range");
        System.out.println("6 - Find vehicles by type (car, truck, SUV, van)");
        System.out.println("7 - List ALL vehicles");
        System.out.println("8 - Add a vehicle");
        System.out.println("9 - Remove a vehicle");
        System.out.println("10 - Sale or Lease Vehicle");
       System.out.println("99 - Quit");
    }

    public void choiceMenu(){
        file();

         boolean run = true;
        while(run){
            displayMenu();
            System.out.print("Choose an option(Please enter a number): ");
            int choice = scanner.nextInt();

             switch (choice){
                case 1:
                    byPrice();
                    break;
                case 2:
                   byMakeAndModel();
                    break;
                case 3:
                    byYearRange();
                    break;
                case 4:
                    byColor();
                    break;
                case 5:
                    byMileage();
                    break;
                case 6:
                    byType();
                    break;
                case 7:
                    allVehicles();
                    break;
                case 8:
                  addVehicles();
                    break;
                case 9:
                    removeVehicles();
                    break;
                 case 10:
                     contractBySaleOrLease();
                     break;
                case 99:
                    System.out.println("||||||| BYE BYE COME AGAIN!!! |||||||");
                    System.out.println("=====================================");
                    run = false;
                default:
                    System.out.println("\n=====Invalid Choice Pick Again=====\n\n");
            }
        }
    }
    //all Vehicles
    private void displayVehicles(ArrayList<Vehicle> vehicles){
        if(vehicles.isEmpty()){
            System.out.println("Nothing to Display");
        }else {
            for(Vehicle v : vehicles){
                System.out.println(v);
            }
        }
    }
    private void allVehicles(){
        displayVehicles(dealership.getAllVehicles());
    }

    //by price
   private void byPrice(){
        System.out.println("Enter min Price: ");
        double min = scanner.nextDouble();
        System.out.println("Enter max Price: ");
       double max = scanner.nextDouble();
        displayVehicles(dealership.getVehiclesByPrice(min, max));
    }

    //make and model
   private void byMakeAndModel(){
        System.out.println("Enter make: ");
       String make = scanner.next();
       System.out.println("Enter model: ");
        String model = scanner.next();
        displayVehicles(dealership.getVehiclesByMakeModel(make, model));
    }

    //by color
    private void byColor(){
        System.out.println("Enter color: ");
        String color = scanner.next();
        displayVehicles(dealership.getVehiclesByColor(color));
   }

    //by year range
    private void byYearRange(){
        System.out.println("Enter year min: ");
        int min = scanner.nextInt();
        System.out.println("Enter year max: ");
        int max = scanner.nextInt();
        displayVehicles(dealership.getVehiclesByYear(min, max));
    }

    // by mileage range
    private void byMileage(){
        System.out.println("Enter min mileage: ");
        int min = scanner.nextInt();
       System.out.println("Enter max mileage: ");
        int max = scanner.nextInt();
        displayVehicles(dealership.getVehiclesByMileage(min,max));
    }

    // by type
    private void byType(){
        System.out.println("Enter type(car, truck, SUV, van): ");
        String type = scanner.next();
        displayVehicles(dealership.getVehiclesByType(type));
    }

    //adding a vehicle
    private void addVehicles(){
        System.out.println("Enter VIN: ");
        int vin = scanner.nextInt();
        System.out.println("Enter year: ");
        int year = scanner.nextInt();
        System.out.println("Enter make: ");
        String make = scanner.next();
        System.out.println("Enter model: ");
        String model = scanner.next();
        System.out.println("Enter Type: ");
        String type = scanner.next();
        System.out.println("Enter color: ");
        String color = scanner.next();
        System.out.println("Enter odometer: ");
        int odometer = scanner.nextInt();
        System.out.println("Enter price: ");
        double price = scanner.nextInt();

        Vehicle v = new Vehicle(vin,year,make,model,type,color,odometer,price);
        dealership.addVehicle(v);
        fileManager.SaveDealership(dealership);
        System.out.println("Vehicle added successfully");

  }

     //remove vehicle
    private void removeVehicles(){
        System.out.println("Enter VIN of the vehicle to be removed: ");
        int vin = scanner.nextInt();
        Vehicle t = null;
     for(Vehicle v : dealership.getAllVehicles()){
            if(v.getVin() == vin){
                t = v;
                break;
            }
        }
        if(t != null){
            dealership.removeVehicle(t);
          fileManager.SaveDealership(dealership);
            System.out.println("Vehicle removed successfully");
        }else  {
            System.out.println("Vehicle not found");
        }
    }

    //sale or lease
    private void contractBySaleOrLease(){
        System.out.print("Enter VIN or vehicle: ");
        int vin = Integer.parseInt(scanner.next());
        Vehicle vehicle = null;

        for(Vehicle v : dealership.getAllVehicles()){
            if(v.getVin() == vin){
                vehicle = v;
                break;
            }
        }
        if(vehicle == null){
            System.out.println("Vehicle not found");
            return;
        }

        System.out.print("Enter Your Name: ");
        String name = scanner.next();
        System.out.print("Enter Your Email: ");
        String email = scanner.next();
        System.out.print("Is this a (1)Sale or (2)Lease?: ");
        int type = Integer.parseInt(scanner.next());

        Contract contract;
        String date = LocalDate.now().toString();

        if(type == 1){
            System.out.print("Would you like to Finance the vehicle? (Yes/No): ");
            boolean isFinance = scanner.next().equals("Yes");
            contract = new SalesContract(date,name,email,vehicle,isFinance);
        }else {
            if(vehicle.getYear() < LocalDate.now().getYear() - 3){
                System.out.println("Vehicle too old To Lease (Must be 3 year or younger).");
                return;
            }
            contract = new LeaseContract(date,name,email,vehicle);
        }
        new ContractDataManager().saveContract(contract);
        dealership.removeVehicle(vehicle);
        new DealershipFileManager().SaveDealership(dealership);

    }

}
