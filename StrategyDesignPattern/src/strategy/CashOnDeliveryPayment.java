package strategy;

public class CashOnDeliveryPayment implements PaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Order placed with Cash on Delivery for ₹" + amount);
        System.out.println("Pay at the time of delivery!");
    }
}
