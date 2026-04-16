import java.util.ArrayList;
import java.util.Scanner;

//Child class Driver is extended from parent User
public class Driver extends User {
    private String licenseNumber;
    ArrayList<Vehicle> vehicleList = new ArrayList<>();
    ArrayList<Fine> fineList = new ArrayList<>();

    //Constructor
    public Driver(String userID, String name, String username, String password, String licenseNumber) {
        super(userID, name, username, password, "Driver");
        this.licenseNumber = licenseNumber;
    }

    //Getters and setters
    public String getLicenseNumber() {
        return licenseNumber;
    }

    public ArrayList<Vehicle> getVehicleList() {
        return vehicleList;
    }

    public ArrayList<Fine> getFineList() {
        return fineList;
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null && !vehicleList.contains(vehicle)) {
            vehicleList.add(vehicle);
        }
    }

    public void addFine(Fine fine) {
        if (fine != null && !fineList.contains(fine)) {
            fineList.add(fine);
        }
    }

    //Shows all the fines issued for this driver
    public void viewFines() {
        if (fineList.isEmpty()) {
            System.out.println("No fines to display");
            return;
        }
        System.out.println("---Driver Fines---");
        for (Fine fine : fineList) {
            fine.displayFineDetails();
            System.out.println();
        }
    }

    //Shows all vehicles registered under this user
    public void viewVehicles() {
        if (vehicleList.isEmpty()) {
            System.out.println("You do not own any vehicles.");
            return;
        }

        System.out.println("---Your Vehicles---");
        for (Vehicle vehicle : vehicleList) {
            System.out.println("Vehicle Number: " + vehicle.getVehicleNo());
            System.out.println("Type: " + vehicle.getType());
            System.out.println("Model: " + vehicle.getModel());
            System.out.println("------------");
        }
    }

    //A method to create Driver objects with user input
    public static Driver createWithInput(Scanner scan) {
        System.out.println("Enter User ID: ");
        String userID = scan.nextLine();
        System.out.println("Enter Name: ");
        String name = scan.nextLine();
        System.out.println("Enter Username: ");
        String username = scan.nextLine();
        System.out.println("Enter Password: ");
        String password = scan.nextLine();
        System.out.println("Enter License Number: ");
        String licenseNumber = scan.nextLine();

        return new Driver(userID, name, username, password, licenseNumber);
    }

    //A method to pay fines issued for that user
    void payFine(Fine fine, TrafficSystem system) {
        if (fine == null) {
            System.out.println("Invalid fine.");
            return;
        }
        if (!fine.getStatus().equalsIgnoreCase("Unpaid")) {
            System.out.println("Fine already paid or invalid status.");
            return;
        }

        //Create a unique Payment ID for each payment receipt
        String paymentId = "PAY" + (system.getPaymentList().size() + 1);
        Payment payment = new Payment(paymentId, fine.getFineID(), fine.getAmount(), "Online");
        payment.processPayment(fine);
        system.getPaymentList().add(payment);
        System.out.println("Payment successful!");
        payment.generateReceipt();
    }


    public void viewPaymentHistory(TrafficSystem system) {
        if (system.getPaymentList().isEmpty()) {
            System.out.println("No payments in system.");
            return;
        }
        System.out.println("---Payment History---");
        boolean anyPayments = false;
        for (Payment p : system.getPaymentList()) { //Circulate through Payment List and generate receipts
            if (p.getFineId() != null && p.getFineId().startsWith("F")) {
                p.generateReceipt();
                System.out.println("-----------------");
                anyPayments = true;
            }
        }
        if (!anyPayments) {
            System.out.println("No payment history found.");
        }
    }

    public boolean unpaidFines() { //To help with displaying a warning message in Driver menu
        for (Fine fine : fineList) {
            if (fine.getStatus().equalsIgnoreCase("Unpaid")) {
                return true;
            }
        }
        return false;
    }

    //viewDashboard method overridden in driver class
    public void viewDashboard(TrafficSystem system) {
        if (unpaidFines()) {
            System.out.println();
            System.out.println("Warning! You have unpaid fines!");
        }
        system.driverMenu(this);
    }
}
