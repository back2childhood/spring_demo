package com.topideal.springdemo.methodFactory;

public abstract class CarFactory{

    protected abstract Car CreateCar();

    public void run() {
        Car car = CreateCar();
        car.run();
    }
}
