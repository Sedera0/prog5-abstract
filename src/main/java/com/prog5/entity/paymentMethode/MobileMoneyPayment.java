package main.java.com.prog5.entity.paymentMethode;

import main.java.com.prog5.entity.Payment;
import main.java.com.prog5.entity.PaymentResult;

public class MobileMoneyPayment implements Payment {
    private final Double serviceFee;

    public MobileMoneyPayment(Double serviceFee) {
        this.serviceFee = serviceFee;
    }

    @Override
    public PaymentResult process(Double amount) {
        Double total = amount + serviceFee;
        return new PaymentResult(amount, serviceFee, total, "MOBILE_MONEY");
    }
}