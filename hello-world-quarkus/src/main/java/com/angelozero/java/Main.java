package com.angelozero.java;

import com.angelozero.quarkus.entity.Car;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Car> cars = new ArrayList<Car>();
        cars.add(new Car(1L, "ferrari"));
        cars.add(new Car(1L, "bmw"));
        cars.add(new Car(1L, "nissan"));

        for (Car car : cars) {
            System.out.println(car.model());
        }
    }
}
