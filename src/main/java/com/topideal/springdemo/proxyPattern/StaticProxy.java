package com.topideal.springdemo.proxyPattern;

public class StaticProxy {
    public static void main(String[] args) {
        Payment realPayment = new RealPayment();
        Payment proxyPayment = new ProxyPayment(realPayment);
        proxyPayment.pay();
    }
}
