package service;

public class CashPayment implements PaymentProcessor {

    @Override
    public boolean processPayment(double amount) {
        if (amount <= 0) {
            return false;
        }

        System.out.println("Cash payment received: $" + amount);
        return true;
    }
}
