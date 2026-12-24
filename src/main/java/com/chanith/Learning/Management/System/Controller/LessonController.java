package com.chanith.Learning.Management.System.Controller;

import com.chanith.Learning.Management.System.Model.Lesson;
import com.chanith.Learning.Management.System.Service.LessonService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
public class LessonController {
    private final LessonService service;

    public LessonController(LessonService service) { this.service = service; }

    @GetMapping("/course/{courseId}")
    public List<Lesson> getByCourse(@PathVariable Long courseId) { return service.getByCourse(courseId); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Lesson create(@RequestBody Lesson lesson) { return service.createLesson(lesson); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.deleteLesson(id); }
}
