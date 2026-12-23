package com.chanith.Learning.Management.System.Service;

import com.chanith.Learning.Management.System.Model.Course;
import com.chanith.Learning.Management.System.Repository.CourseRepository;

import java.util.List;
import java.util.Optional;

public class CourseService {
    private final CourseRepository repo;

    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }

    public List<Course> getAll() {
        return repo.findAll();
    }

    public Optional<Course> getById(Long id) {
        return repo.findById(id);
    }

    public List<Course> search(String keyword) {
        return repo.findByTitle(keyword);
    }

    public List<Course> getByInstructor(Long id) {
        return repo.searchByInstructor_Id(id);
    }
}
