package com.skilllab.backend.controller;
import com.skilllab.backend.entity.Course;
import com.skilllab.backend.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*")
public class CourseController {
    @Autowired private CourseRepository repo;

    @GetMapping public List<Course> getAll() { return repo.findAll(); }
    @PostMapping public Course create(@RequestBody Course c) { return repo.save(c); }
    @PutMapping("/{id}") public Course update(@PathVariable Long id, @RequestBody Course c) {
        c.setCourseId(id); return repo.save(c);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) {
        Course c = repo.findById(id).orElseThrow();
        c.setActive(false); // Soft delete as per requirements
        repo.save(c);
    }
}