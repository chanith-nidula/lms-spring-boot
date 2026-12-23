package com.chanith.Learning.Management.System.Repository;

import com.chanith.Learning.Management.System.Model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course,Long> {

    List<Course> searchByTitleIgnoreCase(String keyword);

    List<Course> searchAllByTitleContainingIgnoreCase(String title);

    List<Course> findByTitle(String keyword);

    List<Course> searchByInstructor_Id(Long instructorId);

}

