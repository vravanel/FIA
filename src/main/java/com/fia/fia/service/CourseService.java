package com.fia.fia.service;

import com.fia.fia.model.Course;
import com.fia.fia.model.Pilot;
import com.fia.fia.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repo;

    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }

    public List<Course> listAll() {
        return repo.findAll();
    }

    public Course create(Course c) {
        return repo.save(c);
    }

    public Course findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Course addPilot(Long courseId, Pilot pilot) {
        Course c = findById(courseId);
        if (c == null || pilot == null)
            return null;
        c.addPilot(pilot);
        return repo.save(c);
    }
}
