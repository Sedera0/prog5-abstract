package main.java.com.prog5.entity.paymentMethode;

import main.java.com.prog5.entity.Payment;
import main.java.com.prog5.entity.PaymentResult;

public class VisaPayment implements Payment {
    private final Double transactionFee;
    
    public VisaPayment(Double transactionFee) {
        this.transactionFee = transactionFee;
    }
    
    @Override
    public PaymentResult process(Double amount) {
        Double total = amount + transactionFee;
        return new PaymentResult(amount, transactionFee, total, "VISA");
    }
}