package ua.edu.ucu.apps.orders.payment;

/** Accepts any account that looks like an e-mail address; counts what was charged. */
public class PayPalPaymentStrategy implements Payment {
    private static final String EMAIL = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$";
    private final String email;
    private double charged;

    public PayPalPaymentStrategy(String email) {
        this.email = email;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || email == null || !email.matches(EMAIL)) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }
}
