package service;

public class CardPayment implements PaymentProcessor {

    private final String last4Digits;

    public CardPayment(String last4Digits) {
        this.last4Digits = last4Digits;
    }

    @Override
    public boolean processPayment(double amount) {
        if (amount <= 0) {
            return false;
        }

        System.out.println(
                "Card payment processed for $" + amount +
                        " (**** " + last4Digits + ")"
        );
        return true;
    }
}
