package com.fia.fia.service;

import com.fia.fia.model.Car;
import com.fia.fia.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {

    private final CarRepository repo;

    public CarService(CarRepository repo) {
        this.repo = repo;
    }

    public List<Car> listAll() {
        return repo.findAll();
    }

    public Car create(Car c) {
        return repo.save(c);
    }

    public Car findById(Long id) {
        return repo.findById(id).orElse(null);
    }
}
