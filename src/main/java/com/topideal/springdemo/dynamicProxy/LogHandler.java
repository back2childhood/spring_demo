package com.topideal.springdemo.dynamicProxy;

import java.lang.reflect.InvocationHandler;

public class LogHandler implements InvocationHandler {
    private Object target;

    public LogHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, java.lang.reflect.Method method, Object[] args) throws Throwable {
        System.out.println("LogHandler: Before method " + method.getName());
        Object result = method.invoke(target, args);
        System.out.println("LogHandler: After method " + method.getName());
        return result;
    }
}
