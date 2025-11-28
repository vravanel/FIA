package com.fia.fia.service;

import com.fia.fia.model.Car;
import com.fia.fia.model.Pilot;
import com.fia.fia.repository.PilotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PilotService {

    private final PilotRepository repo;

    public PilotService(PilotRepository repo) {
        this.repo = repo;
    }

    public List<Pilot> listAll() {
        return repo.findAll();
    }

    public Pilot create(Pilot p) {
        return repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Pilot findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Pilot assignCar(Long pilotId, Car car) {
        Pilot p = findById(pilotId);
        if (p == null)
            return null;
        p.setCar(car);
        return repo.save(p);
    }
}
