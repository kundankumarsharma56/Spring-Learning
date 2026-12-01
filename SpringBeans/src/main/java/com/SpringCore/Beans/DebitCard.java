package com.SpringCore.Beans;

import com.SpringCore.beans.IPayment;
public class DebitCard implements IPayment {

    public DebitCard() {
        System.out.println("Debit Card Service method Executed......");
    }

    @Override
    public boolean processPayment(double billAmt) {
        System.out.println("DebitCard PaymentService Successfully");
        System.out.println("Bill Amount: " + billAmt);

        return true;
    }
}