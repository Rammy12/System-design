package strategy;

public class NetBankingPayment implements PaymentStrategy{
    private String bankName;
    private String accountNumber;

    public NetBankingPayment(String bankName, String accountNumber) {
        this.bankName = bankName;
        this.accountNumber = accountNumber;
    }
    @Override
    public void pay(double amount) {
        System.out.println("Processing net banking payment of ₹" + amount);
        System.out.println("Bank: " + bankName + ", Account No: " + accountNumber);
        System.out.println("Net banking payment successful!");
    }
}
