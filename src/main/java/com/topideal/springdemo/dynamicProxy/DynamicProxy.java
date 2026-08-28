package com.topideal.springdemo.dynamicProxy;

public class DynamicProxy {
    public static void main(String[] args) {
        Payment realPayment = new RealPayment();
        LogHandler handler = new LogHandler(realPayment);
        Payment proxyPayment = (Payment) java.lang.reflect.Proxy.newProxyInstance(
                realPayment.getClass().getClassLoader(),
                realPayment.getClass().getInterfaces(),
                handler
        );
        proxyPayment.pay();
    }
}
