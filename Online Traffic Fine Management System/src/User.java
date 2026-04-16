//Creating a parent class
public abstract class User {
    private String userID;
    private String name;
    private String username;
    private String password;
    private String userType;

    //Constructor
    public User (String userID, String name, String username, String password, String userType) {
        this.userID = userID;
        this.name = name;
        this.username = username;
        this.password = password;
        this.userType = userType;
    }

    //Creating getters and setters
    public String getUserID() {
        return userID;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getUserType() {
        return userType;
    }

    //User login and logout functions
    public boolean login (String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public void logout() {
        System.out.println("Logged out successfully");

    }

    //Abstract method viewDashboard
    public abstract void viewDashboard (TrafficSystem system);
}
