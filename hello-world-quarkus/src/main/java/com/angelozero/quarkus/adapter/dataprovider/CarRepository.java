package com.angelozero.quarkus.adapter.dataprovider;

import com.angelozero.quarkus.adapter.dataprovider.penache.CarEntity;
import io.quarkus.hibernate.orm.rest.data.panache.PanacheEntityResource;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface CarRepository extends PanacheEntityResource<CarEntity, Long> {
}