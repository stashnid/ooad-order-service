package ua.edu.ucu.apps.orders.payment;

/** Accepts a 16-digit card number (spaces allowed) that passes the Luhn check; counts what was charged. */
public class CreditCardPaymentStrategy implements Payment {
    private static final int CARD_LENGTH = 16;

    private final String cardNumber;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber == null ? "" : cardNumber.replace(" ", "");
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || !isValidCard()) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private boolean isValidCard() {
        if (cardNumber.length() != CARD_LENGTH) {
            return false;
        }
        int sum = 0;
        boolean doubleIt = false;
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            char c = cardNumber.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
            int digit = c - '0';
            if (doubleIt) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }
            sum += digit;
            doubleIt = !doubleIt;
        }
        return sum % 10 == 0;
    }
}
