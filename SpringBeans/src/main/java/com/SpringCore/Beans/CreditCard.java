package com.SpringCore.Beans;

import com.SpringCore.beans.IPayment;
public class CreditCard implements IPayment {

    public CreditCard() {
        System.out.println("Credit Card Service method Executed......");
    }

    @Override
    public boolean processPayment(double billAmt) {
        System.out.println("CreditCard PaymentService Successfully");
        System.out.println("Bill Amount: " + billAmt);

        return true;
    }
}