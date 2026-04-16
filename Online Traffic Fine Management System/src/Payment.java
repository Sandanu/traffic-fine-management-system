import java.time.LocalDate;

public class Payment {

    private String paymentId;
    private String fineId;
    private double amountPaid;
    private LocalDate paymentDate;
    private String paymentMethod;

    //Constructor
    public Payment(String paymentId, String fineId, double amountPaid, String paymentMethod) {
        this.paymentId = paymentId;
        this.fineId = fineId;
        this.amountPaid = amountPaid;
        this.paymentMethod = paymentMethod;
        this.paymentDate = LocalDate.now();
    }

    //Getters and setters
    public String getPaymentId() {
        return paymentId;
    }

    public String getFineId() {
        return fineId;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void processPayment (Fine fine) {
        if (fine != null) {
            fine.markAsPaid();
            this.paymentDate = LocalDate.now();
        }
    }

    public void generateReceipt() {
        System.out.println("--Generating Receipt--");
        System.out.println("Receipt ID: " + paymentId);
        System.out.println("Fine ID: " + fineId);
        System.out.println("Amount Paid: Rs. " + amountPaid);
        System.out.println("Date: " + paymentDate);
        System.out.println("Payment method: " + paymentMethod);
    }
}
