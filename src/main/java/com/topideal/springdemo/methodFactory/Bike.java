package com.topideal.springdemo.methodFactory;

public class Bike implements Car {
    @Override
    public void run() {
        System.out.println("Bike is running");
    }
}
