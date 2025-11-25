package main.java.com.prog5.entity;

public class PaymentResult {
    private final Double amount;
    private final Double fees;
    private final Double total;
    private final String method;

    public PaymentResult(Double amount, Double fees, Double total, String method) {
        this.amount = amount;
        this.fees = fees;
        this.total = total;
        this.method = method;
    }

    @Override
    public String toString() {
        return String.format("%s | Amount: %.2f | Fees: %.2f | Total: %.2f",
                method, amount, fees, total);
    }
}