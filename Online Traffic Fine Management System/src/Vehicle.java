import java.util.ArrayList;
import java.util.Scanner;

public class Vehicle {
    private String vehicleNo;
    private String type;
    private String model;
    private Driver registeredOwner;
    private ArrayList<Fine> fines = new ArrayList<>();

    //Constructor
    public Vehicle(String vehicleNo, String type, String model, Driver owner){
        this.vehicleNo = vehicleNo;
        this.type = type;
        this.model = model;
        this.registeredOwner = owner;
        this.fines = new ArrayList<>();
    }

    //Getters and setters
    public String getVehicleNo() {
        return vehicleNo;
    }

    public String getType() {
        return type;
    }

    public String getModel() {
        return model;
    }

    public Driver getRegisteredOwner() {
        return registeredOwner;
    }

    public void setRegisteredOwner(Driver newOwner) {
        this.registeredOwner = newOwner;
    }

    public ArrayList<Fine> getFines() {
        return fines;
    }

    //A method to create a Vehicle object with user input
    public static Vehicle createWithInput (Scanner scan, Driver owner) {
        System.out.println("Enter vehicle number: ");
        String vehicleNo = scan.nextLine();
        System.out.println("Enter vehicle type: ");
        String type = scan.nextLine();
        System.out.println("Enter vehicle model: ");
        String model = scan.nextLine();

        return new Vehicle(vehicleNo, type, model, owner);
    }

    void displayVehicleDetails() {
        System.out.println("Vehicle Number: " + vehicleNo);
        System.out.println("Type: " + type);
        System.out.println("model: " + model);

        if (registeredOwner != null) {
            System.out.println("Registered Owner: " + registeredOwner.getName());
            System.out.println("Owner Licence: " + registeredOwner.getLicenseNumber());
        } else {
            System.out.println("Vehicle currently not registered");
        }
    }

    void linkFine(Fine fine) { //To link an issued fine to a vehicle
        if (fine == null) {
            return;
        }
        if (!fines.contains(fine)) {
            fines.add(fine);
        }
        if (registeredOwner != null) {
            registeredOwner.addFine(fine);
        }
    }
}