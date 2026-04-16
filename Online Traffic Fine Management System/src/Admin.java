import java.util.Scanner;

//Child class Admin is extended from parent User
public class Admin extends User {
    private String adminID;

    //Constructor
    public Admin (String userID, String name, String username, String password, String adminID) {
        super(userID, name, username, password, "Admin");
        this.adminID = adminID;
    }

    //A method to create Admin objects with user input
    public static Admin createWithInput(Scanner scan) {
        System.out.print("Enter User ID: ");
        String userID = scan.nextLine();
        System.out.print("Enter Name: ");
        String name = scan.nextLine();
        System.out.print("Enter Username: ");
        String username = scan.nextLine();
        System.out.print("Enter Password: ");
        String password = scan.nextLine();
        System.out.print("Enter Admin ID: ");
        String adminId = scan.nextLine();

        return new Admin(userID, name, username, password, adminId);
    }


    //Generates a report on paid, unpaid and total fines
    public void generateReport (TrafficSystem system) {
        int paid = 0;
        int unpaid = 0;

        //Uses a for loop to circulate through all the fines and count paid & unpaid fines separately
        for (Fine f : system.fineList) {
            if (f.getStatus().equals("Paid")) {
                paid++;
            } else {
                unpaid++;
            }
        }
        int total_fines = paid + unpaid;

        System.out.println("* Number of paid and unpaid fines *");
        System.out.println("Paid fines: " + paid);
        System.out.println("Unpaid fines: " + unpaid);
        System.out.println("Total number of fines issued: " + total_fines);
    }

    //A method to view all fines registered the system
    public void viewAllFines(TrafficSystem system) {
        if (system.fineList.isEmpty()) {
            System.out.println("No fines issued");
        } else {
            //Uses a for loop to circulate through all the fines and runs displayFineDetails method on each fine
            for (Fine f : system.fineList) {
                f.displayFineDetails();
                System.out.println();

            }
        }
    }

    //Admin's main User Manage method
    public void manageUsers(TrafficSystem system) {
        Scanner scan = new Scanner(System.in);
        while (true) {
            System.out.println("\n---User Management---");
            System.out.println("1. Add user");
            System.out.println("2. Remove user");
            System.out.println("3. View all users");
            System.out.println("4. Add vehicle to driver");
            System.out.println("5. Transfer ownership of a vehicle");
            System.out.println("6. Back");
            System.out.print("Select option: ");

            int choice;
            try {
                choice = Integer.parseInt(scan.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    //Select the type of user to add
                    System.out.println("* Select type to add * " +
                            "\n1. Driver " +
                            "\n2. Police Officer " +
                            "\n3. Admin " +
                            "\n4. Back");
                    System.out.println("Select option: ");
                    int t;
                    try {
                        t = Integer.parseInt(scan.nextLine());
                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                        break;
                    }
                    //Create a temporary User object called newUser
                    User newUser = null;
                    if (t == 1) {
                        newUser = Driver.createWithInput(scan);
                    } else if (t == 2) {
                        newUser = PoliceOfficer.createWithInput(scan);
                    } else if (t == 3) {
                        newUser = Admin.createWithInput(scan);
                    } else if (t == 4) {
                        return;
                    } else {
                        System.out.println("Invalid type.");
                        break;
                    }

                    //Adds the newly made user to the userList array
                    system.getUserList().add(newUser);
                    System.out.println("User added successfully.");
                }

                case 2 -> {
                    System.out.print("Enter username to remove: ");
                    String uname = scan.nextLine();
                    //Create temporary User object called toRemove to catch the target user
                    User toRemove = null;
                    for (User user : system.getUserList()) {
                        if (user.getUsername().equals(uname)) {
                            toRemove = user;
                            break;
                        }
                    }
                    if (toRemove != null) {
                        system.getUserList().remove(toRemove);
                        System.out.println("User removed.");
                    } else {
                        System.out.println("User not found.");
                    }
                }

                case 3 -> {
                    System.out.println("---Registered Users---");
                    for (User user : system.getUserList()) {
                        System.out.println("ID: " + user.getUserID() + " || Name: " + user.getName() + " || Username: " + user.getUsername() + " || Type: " + user.getUserType());
                    }
                }

                case 4 -> {
                    System.out.println("Enter driver's username: ");
                    String uname = scan.nextLine();

                    //Create a temporary Driver object to catch the target Driver
                    Driver thisDriver = null;

                    //A for loop to circulate through UserList array and find the target user
                    for (User user : system.getUserList()) {
                        //Makes sure the user is actually a driver
                        if (user instanceof Driver driver && user.getUsername().equals(uname)) {
                            thisDriver = driver;
                            break;
                        }
                    }

                    if (thisDriver == null) {
                        System.out.println("Driver not found.");
                        break;
                    }

                    System.out.println("Adding new vehicle for " + thisDriver.getName());
                    Vehicle newVehicle = Vehicle.createWithInput(scan, thisDriver);
                    thisDriver.addVehicle(newVehicle);
                    System.out.println("Vehicle added successfully.");
                }

                case 5 -> {
                    System.out.println("Enter vehicle number: ");
                    String vehicleNo = scan.nextLine();

                    //Create temporary variables for vehicle and driver
                    Vehicle thisVehicle = null;
                    Driver currentOwner = null;

                    //For loop to circulate through user list
                    for (User user : system.getUserList()) {
                        if (user instanceof Driver driver) { //Confirms the target user is actually a Driver and store it in a new temp. object
                            for (Vehicle vehicle : driver.getVehicleList()) { //Circulate through target driver's vehicle list
                                if (vehicle.getVehicleNo().equals(vehicleNo)) {
                                    thisVehicle = vehicle;
                                    currentOwner = driver;
                                    break;
                                }
                            }
                        }
                        if (thisVehicle != null) {
                            break;
                        }
                    }
                    if (thisVehicle == null) {
                        System.out.println("Vehicle not found in system.");
                        break;
                    }
                    System.out.println("Current owner: " + currentOwner.getName());
                    System.out.println("Enter new owner's username: ");
                    String newOwnerUsername = scan.nextLine();

                    Driver newOwner = null;
                    for (User user : system.getUserList()) {
                        if (user instanceof Driver driver && driver.getUsername().equals(newOwnerUsername)) {
                            newOwner = driver;
                            break;
                        }
                    }
                    if (newOwner == null) {
                        System.out.println("New owner not found");
                        break;
                    }
                    currentOwner.getVehicleList().remove(thisVehicle);
                    newOwner.addVehicle(thisVehicle);
                    thisVehicle.setRegisteredOwner(newOwner);

                    System.out.println("Ownership of vehicle " + thisVehicle.getVehicleNo() + " successfully transferred to " + newOwner.getName());
                }

                case 6 -> {
                    return;
                }

                default -> System.out.println("Invalid option.");
            }
        }
    }

    //viewDashboard method overridden in admin class
    public void viewDashboard (TrafficSystem system) {
        system.adminMenu(this);
    }
}
