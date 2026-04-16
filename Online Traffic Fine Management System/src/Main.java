import java.util.Scanner;
//Initializes the system.
public class Main {
    public static void main(String[] args) {
        TrafficSystem system = new TrafficSystem(); // Creates the central system object that manages users, fines, payments
        Scanner scan = new Scanner(System.in);

        //A demo admin object created for ease of demonstration.
        Admin admin1 = new Admin("A001", "Admin", "admin", "admin123", "admin1");
        system.userList.add(admin1);

        system.mainMenu();
    }
}
