package com.topideal.springdemo.simpleFactory;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SimpleFactory {
    public static void main(String[] args) {
        CarFactory carFactory = new CarFactory();
        Car car1 = carFactory.createCar("bike");
        car1.run();
        Car car2 = carFactory.createCar("trunk");
        car2.run();

//         thread pool demo
//        ExecutorService executorService = Executors.newFixedThreadPool(5);
//        for(int i = 0; i < 10; ++ i){
//
//        }
    }
}
