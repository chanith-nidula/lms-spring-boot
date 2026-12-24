package com.chanith.Learning.Management.System.Controller;

import com.chanith.Learning.Management.System.Model.Enrollment;
import com.chanith.Learning.Management.System.Service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) { this.service = service; }

    @GetMapping("/student/{studentId}")
    public List<Enrollment> getByStudent(@PathVariable Long studentId) { return service.getByStudent(studentId); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Enrollment enroll(@RequestBody Enrollment enrollment) { return service.enroll(enrollment); }

    @DeleteMapping("/{id}")
    public void unenroll(@PathVariable Long id) { service.unenroll(id); }
}
