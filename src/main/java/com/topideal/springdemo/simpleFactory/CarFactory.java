package com.topideal.springdemo.simpleFactory;

public class CarFactory  {

    public static Car createCar(String type) {
        if (type.equals("bike")) {
            return new Bike();
        } else if (type.equals("trunk")) {
            return new Truck();
        } else {
            throw new IllegalArgumentException("Unknown car type: " + type);
        }
    }
}
