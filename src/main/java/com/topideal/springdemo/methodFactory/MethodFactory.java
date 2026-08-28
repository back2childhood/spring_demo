package com.topideal.springdemo.methodFactory;

public class MethodFactory {
    public static void main(String[] args) {
        // Create an instance of the MethodFactory class
        CarFactory car = new BikeFactory();
        car.run();

        car = new TruckFactory();
        car.run();
    }
}
