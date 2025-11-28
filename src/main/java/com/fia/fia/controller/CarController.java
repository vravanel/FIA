package com.fia.fia.controller;

import com.fia.fia.model.Car;
import com.fia.fia.service.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    public List<Car> list() {
        return carService.listAll();
    }

    @PostMapping
    public ResponseEntity<Car> create(@RequestBody Car body) {
        Car created = carService.create(new Car(body.getName(), body.getSpeedKmH()));
        return ResponseEntity.created(URI.create("/cars/" + created.getId())).body(created);
    }
}
