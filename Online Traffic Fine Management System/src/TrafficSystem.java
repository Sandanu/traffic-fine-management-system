import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class TrafficSystem { //Stores all users, fines and payments

    public ArrayList<User> userList = new ArrayList<>();
    public ArrayList<Fine> fineList = new ArrayList<>();
    public ArrayList<Payment> paymentList = new ArrayList<>();

    Scanner scan = new Scanner(System.in);

    //Getters
    public ArrayList<User> getUserList() {
        return userList;
    }

    public ArrayList<Fine> getFineList() {
        return fineList;
    }

    public ArrayList<Payment> getPaymentList() {
        return paymentList;
    }

    public void mainMenu() {
        while (true) {
            System.out.println("\n---WELCOME TO ONLINE TRAFFIC FINE MANAGEMENT SYSTEM---");

            System.out.print("Username: ");
            String username = scan.nextLine();

            System.out.print("Password: ");
            String password = scan.nextLine();

            boolean loggedIn = false;

            for (User user : userList) { //Cycle through all users until usernames match
                if (user.login(username, password)) {
                    user.viewDashboard(this);
                    loggedIn = true;
                    break;
                }
            }
            if (!loggedIn) {
                System.out.println("Invalid Login \n");
            }
        }
    }

    public void driverMenu(Driver driver) {
        while (true) {
            System.out.println("\n ---Welcome to " + driver.getName() + "'s Driver Menu---");
            System.out.println("1. View my vehicles");
            System.out.println("2. View fines");
            System.out.println("3. Pay fine");
            System.out.println("4. View payment history");
            System.out.println("5. Logout");
            System.out.print("Select option: ");

            int decision;
            try {
                decision = Integer.parseInt(scan.nextLine()); //Tries to read what the user enters as a string and if success convert it to an int
            } catch (Exception e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (decision) {
                case 1 ->
                    driver.viewVehicles();

                case 2 ->
                    driver.viewFines();

                case 3 -> {
                    System.out.print("Enter Fine ID: ");
                    String fineID = scan.nextLine();

                    Fine thisFine = null;
                    for (Fine fine : driver.getFineList()) {
                        if (fine.getFineID().equals(fineID)) {
                            thisFine = fine;
                            break;
                        }
                    }

                    if (thisFine == null) {
                        System.out.println("Fine not found.");
                        break;
                    }

                    try {
                        driver.payFine(thisFine, this);
                    } catch (Exception e) {
                        System.out.println("Error processing payment.");
                    }
                }

                case 4 ->
                    driver.viewPaymentHistory(this);

                case 5 -> {
                    driver.logout();
                    return;
                }

                default ->
                    System.out.println("Invalid option.");
            }
        }
    }

    public void officerMenu(PoliceOfficer officer) {
        while (true) {
            System.out.println("\n---Welcome to " + officer.getName() + "'s Police Officer Menu---");
            System.out.println("1. Issue fine");
            System.out.println("2. View issued fines");
            System.out.println("3. Logout");
            System.out.print("Select option: ");

            int decision;
            try {
                decision = Integer.parseInt(scan.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (decision) {
                case 1 -> {
                    System.out.print("Enter Vehicle Number: ");
                    String vehicleNo = scan.nextLine();
                    Vehicle thisVehicle = null;

                    for (User user : userList) { //Cycle through userList using a temp. variable 'user'
                        if (user instanceof Driver driver) { //If the user is actually a Driver stores it in 'driver'
                            for (Vehicle vehicle : driver.getVehicleList()) {
                                if (vehicle.getVehicleNo().equals(vehicleNo)) {
                                    thisVehicle = vehicle;
                                    break;
                                }
                            }
                        }
                    }

                    if (thisVehicle == null) {
                        System.out.println("Vehicle not found!");
                        break;
                    }

                    System.out.print("Enter offence: ");
                    String offence = scan.nextLine();

                    System.out.print("Enter fine amount: ");
                    double amount;
                    try {
                        amount = Double.parseDouble(scan.nextLine());
                    } catch (Exception e) {
                        System.out.println("Invalid amount!");
                        break;
                    }

                    officer.issueFine(thisVehicle, offence, amount, this);
                }

                case 2 ->
                    officer.viewIssuedFines();

                case 3 -> {
                    officer.logout();
                    return;
                }

                default ->
                    System.out.println("Invalid option.");
            }
        }
    }

    public void adminMenu(Admin admin) {
        while (true) {
            System.out.println("\n---Welcome to " + admin.getName() + "'s Admin Menu---");
            System.out.println("1. View all fines");
            System.out.println("2. Generate report");
            System.out.println("3. Manage users");
            System.out.println("4. Logout");
            System.out.print("Select option: ");

            int decision;
            try {
                decision = Integer.parseInt(scan.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (decision) {
                case 1 ->
                    admin.viewAllFines(this);

                case 2 ->
                    admin.generateReport(this);

                case 3 ->
                    admin.manageUsers(this);

                case 4 -> {
                    admin.logout();
                    return;
                }

                default ->
                    System.out.println("Invalid option.");
            }
        }
    }
}
