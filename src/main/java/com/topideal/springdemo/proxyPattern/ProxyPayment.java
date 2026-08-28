package com.topideal.springdemo.proxyPattern;

public class ProxyPayment implements Payment {
    private Payment payment;
    public ProxyPayment(Payment payment) {
        this.payment = payment;
    }
    public void pay(){
        System.out.println("ProxyPayment: Before payment...");
        payment.pay();
        System.out.println("ProxyPayment: After payment...");
    }
}
