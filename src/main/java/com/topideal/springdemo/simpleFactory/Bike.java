package com.topideal.springdemo.simpleFactory;

public class Bike implements Car {
    @Override
    public void run() {
        System.out.println("Bike is running");
    }
}
