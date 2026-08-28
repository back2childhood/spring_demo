package com.topideal.springdemo.proxyPattern;

public class RealPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("RealPayment: Processing payment...");
    }
}
