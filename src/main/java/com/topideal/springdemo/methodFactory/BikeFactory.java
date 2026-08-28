package com.topideal.springdemo.methodFactory;

public class BikeFactory extends CarFactory {

    @Override
    protected Car CreateCar() {
        return new Bike();
    }
}
