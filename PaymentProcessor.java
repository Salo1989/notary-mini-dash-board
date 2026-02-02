package service;

public interface PaymentProcessor {

    /**
     * Process a payment and return true if successful
     */
    boolean processPayment(double amount);
}
