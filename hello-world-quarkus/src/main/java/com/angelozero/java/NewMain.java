package com.angelozero.java;

import com.angelozero.quarkus.entity.Car;

import java.util.List;

public class NewMain {
    void main() {
        var cars = List.of(
                new Car(1L, "ferrari"),
                new Car(1L, "bmw"),
                new Car(1L, "nissan"));

        cars.stream()
                .map(car -> "The car model is: " + car.model())
                .forEach(System.out::println);
    }
}

