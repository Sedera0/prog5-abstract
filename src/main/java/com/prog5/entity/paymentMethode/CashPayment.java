package main.java.com.prog5.entity.paymentMethode;

import main.java.com.prog5.entity.Payment;
import main.java.com.prog5.entity.PaymentResult;

public class CashPayment implements Payment {
    private final Double givenAmount;

    public CashPayment(Double givenAmount) {
        this.givenAmount = givenAmount;
    }

    @Override
    public PaymentResult process(Double amount) {
        Double change = givenAmount - amount;
        Double fees = 0.0;

        if (change < 0) {
            throw new IllegalArgumentException(
                    String.format("Insufficient cash: given %.2f, required %.2f",
                            givenAmount, amount));
        }

        return new PaymentResult(amount, fees, amount, "CASH");
    }
}