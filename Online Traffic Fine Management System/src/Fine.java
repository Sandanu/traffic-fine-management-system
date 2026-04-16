import java.time.LocalDate;

public class Fine {
    private String fineID;
    private String vehicleNo;
    private String offenceType;
    private double amount;
    private LocalDate dateIssued;
    private String status;


    //Constructor
    public Fine (String fineID, String vehicleNo, String offenceType, double amount, LocalDate dateIssued) {
        this.fineID = fineID;
        this.vehicleNo = vehicleNo;
        this.offenceType = offenceType;
        this.amount = amount;
        this.dateIssued = dateIssued;
        this.status = "Unpaid";
    }

    //Getters and setters
    public String getFineID() {
        return fineID;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public String getOffenceType() {
        return offenceType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDateIssued() {
        return dateIssued;
    }

    public String getStatus() {
        return status;
    }

    public void markAsPaid() {
        this.status = "Paid";
    }

    public void displayFineDetails() {
        System.out.println("Fine ID: " + fineID);
        System.out.println("Vehicle Number: " + vehicleNo);
        System.out.println("Offence: " + offenceType);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Issued Date: " + dateIssued);
        System.out.println("Status: " + status);
    }
}
