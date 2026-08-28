package com.topideal.springdemo.dynamicProxy;

public class RealPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("RealPayment: Processing payment...");
    }
}
