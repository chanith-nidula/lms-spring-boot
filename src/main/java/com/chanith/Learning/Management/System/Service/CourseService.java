package com.chanith.Learning.Management.System.Service;

import com.chanith.Learning.Management.System.Model.Course;
import com.chanith.Learning.Management.System.Repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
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
        return repo.searchByTitleIgnoreCase(keyword);
    }

    public List<Course> getByInstructor(Long id) {
        return repo.searchByInstructor_Id(id);
    }

    //Update

    public Course createCourse(Course course) {
        course.setId(null);
        return repo.save(course);
    }

    public Optional<Course> updateCourse(Long id, Course data) {
        return repo.findById(id).map(course -> {
            course.setTitle(data.getTitle());
            course.setDescription(data.getDescription());
            return repo.save(course);
        });
    }


    //Delete

    public void deleteCourse(Long id){
        repo.deleteById(id);
    }



}
