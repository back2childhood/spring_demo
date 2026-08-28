package com.topideal.springdemo.cglib;

import org.springframework.cglib.proxy.InvocationHandler;
import org.springframework.cglib.proxy.MethodInterceptor;
import org.springframework.cglib.proxy.MethodProxy;

public class TransactionHandler implements MethodInterceptor{

    private Object target;

    public TransactionHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object intercept(Object obj, java.lang.reflect.Method method, Object[] args, MethodProxy proxy) throws Throwable {
        System.out.println("Transaction start");
        Object result = method.invoke(target, args);
        System.out.println("Transaction end");
        return result;
    }
}
