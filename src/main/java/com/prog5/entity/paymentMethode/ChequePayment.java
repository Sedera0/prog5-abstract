package main.java.com.prog5.entity.paymentMethode;

import main.java.com.prog5.entity.Payment;
import main.java.com.prog5.entity.PaymentResult;

public class ChequePayment implements Payment {
    private static final Double PROCESSING_FEE = 500.0;

    @Override
    public PaymentResult process(Double amount) {
        Double total = amount + PROCESSING_FEE;
        return new PaymentResult(amount, PROCESSING_FEE, total, "CHEQUE");
    }
}