package strategy;

public class UPIPayment implements PaymentStrategy{
    private String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }
    @Override
    public void pay(double amount) {
        System.out.println("Processing UPI payment of ₹" + amount);
        System.out.println("Using UPI ID: " + upiId);
        System.out.println("UPI payment successful!");
    }
}
