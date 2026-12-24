package com.chanith.Learning.Management.System.Controller;

import com.chanith.Learning.Management.System.Model.Course;
import com.chanith.Learning.Management.System.Service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }


    @GetMapping
    public List<Course> getAll() {
        return service.getAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Course> getById(@PathVariable Long id) {
        return ResponseEntity.of(service.getById(id));
    }


    @GetMapping("/search")
    public List<Course> search(@RequestParam String keyword) {
        return service.search(keyword);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Course create(@Valid @RequestBody Course course) {
        return service.createCourse(course);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteCourse(id);
    }
}