package com.angelozero.quarkus.usecase;

import com.angelozero.quarkus.adapter.dataprovider.CarRepository;
import com.angelozero.quarkus.entity.Car;
import io.quarkus.panache.common.Page;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class GetCarUseCase {

    @Inject
    private CarRepository carRepository;

    public List<Car> execute() {
        try {
            return carRepository.list(Page.ofSize(10), Sort.empty())
                    .stream().map(carEntity -> new Car(carEntity.id, carEntity.getModel()))
                    .toList();

        } catch (Exception ex) {
            throw new RuntimeException("Fail to get a list of cars: " + ex.getMessage());
        }
    }
}
