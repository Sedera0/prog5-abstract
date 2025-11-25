package main.java.com.prog5;

import main.java.com.prog5.entity.Purchase;
import main.java.com.prog5.entity.paymentMethode.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PAYMENT PROCESSING ===");

        VisaPayment visa = new VisaPayment(2_000.0);
        ChequePayment cheque = new ChequePayment();
        MobileMoneyPayment mobile = new MobileMoneyPayment(1_000.0);
        CashPayment cash = new CashPayment(15_000.0);

        Purchase purchase1 = new Purchase(visa, 10_000.0);
        Purchase purchase2 = new Purchase(cheque, 10_000.0);
        Purchase purchase3 = new Purchase(mobile, 10_000.0);
        Purchase purchase4 = new Purchase(cash, 10_000.0);

        purchase1.displayPayment();
        purchase2.displayPayment();
        purchase3.displayPayment();
        purchase4.displayPayment();

        System.out.println("=== END OF PROCESSING ===");
    }
}