package com.SpringCore.beans;
import com.SpringCore.beans.IPayment;
public class PaymentService {

    private final com.SpringCore.beans.IPayment payment;

    public PaymentService(IPayment payment) {
        this.payment = payment;
    }

    public void doPayment(double billAmt) {

        boolean status = payment.processPayment(billAmt);

        if (status) {
            System.out.println("Payment Successful");
        } else {
            System.out.println("Payment Failed");
        }
    }
}