package com.topideal.springdemo.methodFactory;

public class Truck implements Car {
    @Override
    public void run() {
        System.out.println("Truck is running");
    }
}
