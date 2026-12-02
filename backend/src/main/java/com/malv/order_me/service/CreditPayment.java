package com.malv.order_me.service;

public class CreditPayment implements PaymentService{

    @Override
    public String pay(String amount) {
        return String.format("You have pay RM%s using Credit Card Payment", amount);
    }
}
