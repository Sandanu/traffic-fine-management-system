import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

//Child class PoliceOfficer is extended from parent User
public class PoliceOfficer extends User {
    private String badgeID;
    private ArrayList<Fine> issuedFines = new ArrayList<>();

    //Constructor
    public PoliceOfficer (String userID, String name, String username, String password, String badgeID) {
        super(userID, name, username, password, "Police Officer");
        this.badgeID = badgeID;
    }

    //A method to create PoliceOfficer objects with user input
    public static PoliceOfficer createWithInput (Scanner scan) {
        System.out.println("Enter User ID: ");
        String userID = scan.nextLine();
        System.out.println("Enter name: ");
        String name = scan.nextLine();
        System.out.println("Enter username: ");
        String username = scan.nextLine();
        System.out.println("Enter Password: ");
        String password = scan.nextLine();
        System.out.println("Enter badge ID: ");
        String badgeID = scan.nextLine();

        return new PoliceOfficer(userID, name, username, password, badgeID);
    }

    public void issueFine(Vehicle vehicle, String offenceType, double amount, TrafficSystem system) {
        if (vehicle == null) {
            System.out.println("Invalid vehicle.");
            return;
        }
        String fineId = "F" + (system.getFineList().size() + 1); //Create a unique fine ID for each fine. Fine IDs will always start with 'F'
        Fine fine = new Fine(fineId, vehicle.getVehicleNo(), offenceType, amount, LocalDate.now());
        vehicle.linkFine(fine); //Links the new fine to the vehicle
        issuedFines.add(fine); //Adds the new fine to the issuedFines array of police officer
        system.getFineList().add(fine); //Adds the new fine to the fineList in main system
        System.out.println("Fine issued successfully: " + fineId);
    }

    public void viewIssuedFines() {
        if (issuedFines.isEmpty()) {
            System.out.println("No fines issued by you yet.");
            return;
        }
        System.out.println("=== Fines issued by you ===");
        for (Fine f : issuedFines) { //Cycle through all fines
            f.displayFineDetails();
            System.out.println("-------------------");
        }
    }

    public void viewDashboard (TrafficSystem system) {
        system.officerMenu(this);
    }
}
