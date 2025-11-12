package com.angelozero.quarkus.adapter.entrypoint;

import com.angelozero.quarkus.adapter.entrypoint.rest.CarRest;
import com.angelozero.quarkus.entity.Car;
import com.angelozero.quarkus.usecase.GetCarUseCase;
import com.angelozero.quarkus.usecase.SaveCarUseCase;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/api/car")
public class CarController {

    @Inject
    private GetCarUseCase getCarUseCase;

    @Inject
    private SaveCarUseCase saveCarUseCase;

    @GET
    public List<CarRest> getCar() {
        return getCarUseCase.execute().stream()
                .map(car -> new CarRest(car.id(), car.model()))
                .toList();
    }

    @POST
    public CarRest save(CarRest carRest) {
        var carSaved = saveCarUseCase.execute(new Car(carRest.id(), carRest.model()));
        return new CarRest(carSaved.id(), carSaved.model());
    }
}