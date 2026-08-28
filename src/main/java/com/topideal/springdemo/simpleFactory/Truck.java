package com.topideal.springdemo.simpleFactory;

public class Truck implements Car {
    @Override
    public void run() {
        System.out.println("Truck is running");
    }
}
