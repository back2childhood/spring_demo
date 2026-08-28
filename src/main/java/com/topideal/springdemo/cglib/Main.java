package com.topideal.springdemo.cglib;

import org.springframework.cglib.proxy.Enhancer;

public class Main {
    public static void main(String[] args) {
        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(UserService.class);
        enhancer.setCallback(new TransactionHandler(new UserService()));
        UserService proxyUserService = (UserService) enhancer.create();
        proxyUserService.createUser("John Doe");

    }
}
