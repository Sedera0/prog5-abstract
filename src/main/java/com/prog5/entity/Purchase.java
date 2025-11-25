package main.java.com.prog5.entity;

public class Purchase {
    private final Payment paymentMethod;
    private final Double amount;

    public Purchase(Payment paymentMethod, Double amount) {
        this.paymentMethod = paymentMethod;
        this.amount = amount;
    }

    public PaymentResult processPayment() {
        return paymentMethod.process(amount);
    }

    // Nouvelle méthode pour affichage clair
    public void displayPayment() {
        PaymentResult result = processPayment();
        System.out.println("💳 Payment Result: " + result);
    }
}