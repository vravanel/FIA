package com.fia.fia.controller;

import com.fia.fia.model.Course;
import com.fia.fia.model.Pilot;
import com.fia.fia.service.CourseService;
import com.fia.fia.service.PilotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;
    private final PilotService pilotService;

    public CourseController(CourseService courseService, PilotService pilotService) {
        this.courseService = courseService;
        this.pilotService = pilotService;
    }

    @PostMapping
    public ResponseEntity<Course> create(@RequestBody Course body) {
        Course created = courseService.create(new Course(body.getName(), body.getCountry()));
        return ResponseEntity.created(URI.create("/courses/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> get(@PathVariable Long id) {
        Course c = courseService.findById(id);
        if (c == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(c);
    }

    @PostMapping("/{courseId}/pilot/{pilotId}")
    public ResponseEntity<Course> addPilot(@PathVariable Long courseId, @PathVariable Long pilotId) {
        Pilot p = pilotService.findById(pilotId);
        if (p == null)
            return ResponseEntity.notFound().build();
        Course updated = courseService.addPilot(courseId, p);
        if (updated == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/{id}/vitesse/{kmh}/start")
    public ResponseEntity<String> start(@PathVariable Long id, @PathVariable double kmh) {
        Course c = courseService.findById(id);
        if (c == null)
            return ResponseEntity.notFound().build();

        String result = c.getPilots().stream()
                .filter(p -> p.getCar() != null && p.getCar().getSpeedKmH() > kmh)
                .map(p -> String.format("Le pilote '%s' peut participer à la course avec sa voiture '%s'", p.getName(),
                        p.getCar().getName()))
                .collect(Collectors.joining("\n"));

        return ResponseEntity.ok(result);
    }
}
