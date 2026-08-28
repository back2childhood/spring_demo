package com.topideal.springdemo.methodFactory;

public class TruckFactory extends CarFactory {

    @Override
    protected Car CreateCar() {
        return new Truck();
    }
}
