package com.fia.fia.controller;

import com.fia.fia.model.Car;
import com.fia.fia.model.Pilot;
import com.fia.fia.service.CarService;
import com.fia.fia.service.PilotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/pilots")
public class PilotController {

    private final PilotService pilotService;
    private final CarService carService;

    public PilotController(PilotService pilotService, CarService carService) {
        this.pilotService = pilotService;
        this.carService = carService;
    }

    @GetMapping
    public List<Pilot> list() {
        return pilotService.listAll();
    }

    @PostMapping
    public ResponseEntity<Pilot> create(@RequestBody Pilot body) {
        Pilot created = pilotService.create(new Pilot(body.getName()));
        return ResponseEntity.created(URI.create("/pilots/" + created.getId())).body(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        pilotService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{pilotId}/car/{carId}")
    public ResponseEntity<Pilot> assignCar(@PathVariable Long pilotId, @PathVariable Long carId) {
        Car car = carService.findById(carId);
        if (car == null)
            return ResponseEntity.notFound().build();
        Pilot updated = pilotService.assignCar(pilotId, car);
        if (updated == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }
}
