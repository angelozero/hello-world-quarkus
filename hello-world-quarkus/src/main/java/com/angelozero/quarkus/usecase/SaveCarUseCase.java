package com.angelozero.quarkus.usecase;

import com.angelozero.quarkus.adapter.dataprovider.CarRepository;
import com.angelozero.quarkus.adapter.dataprovider.penache.CarEntity;
import com.angelozero.quarkus.entity.Car;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class SaveCarUseCase {

    @Inject
    private CarRepository carRepository;

    @Transactional
    public Car execute(Car car) {
        try {
            var carToSave = new CarEntity();
            carToSave.setModel(car.model());
            var carSaved = carRepository.add(carToSave);

            return new Car(carSaved.id, carSaved.getModel());

        } catch (Exception ex) {
            throw new RuntimeException("Fail to save a car");
        }
    }
}
