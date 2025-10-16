import context.PaymentContext;
import strategy.CashOnDeliveryPayment;
import strategy.CreditCardPayment;
import strategy.NetBankingPayment;
import strategy.UPIPayment;

public class Main {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();

        // 1. Pay using Credit Card
        context.setPaymentStrategy(new CreditCardPayment("1234-5678-9876", "Ramesh Kumar"));
        context.makePayment(2500.0);

        System.out.println("---------------------------");

        // 2. Pay using UPI
        context.setPaymentStrategy(new UPIPayment("ramesh@upi"));
        context.makePayment(1500.0);

        System.out.println("---------------------------");

        // 3. Pay using Net Banking
        context.setPaymentStrategy(new NetBankingPayment("HDFC Bank", "9876543210"));
        context.makePayment(3000.0);

        System.out.println("---------------------------");

        // 4. Pay using Cash on Delivery
        context.setPaymentStrategy(new CashOnDeliveryPayment());
        context.makePayment(1200.0);
    }
}