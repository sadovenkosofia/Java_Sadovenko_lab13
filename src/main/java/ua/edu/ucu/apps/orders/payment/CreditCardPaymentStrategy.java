package ua.edu.ucu.apps.orders.payment;

/** Accepts a 16-digit card number (spaces allowed) that passes the Luhn check; counts what was charged. */
public class CreditCardPaymentStrategy implements Payment {
    private final String cardNumber;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber == null ? null : cardNumber.replace(" ", "");
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || !isValid()) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private boolean isValid() {
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            return false;
        }
        int sum = 0;
        boolean second = false;
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int d = cardNumber.charAt(i) - '0';
            if (second) {
                d *= 2;
                if (d > 9) {
                    d -= 9;
                }
            }
            sum += d;
            second = !second;
        }
        return sum % 10 == 0;
    }
}
