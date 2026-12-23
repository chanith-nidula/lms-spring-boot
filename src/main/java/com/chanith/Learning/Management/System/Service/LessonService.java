package com.chanith.Learning.Management.System.Service;

import com.chanith.Learning.Management.System.Model.Lesson;
import com.chanith.Learning.Management.System.Repository.LessonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LessonService {
    public final LessonRepository repo;

    public LessonService(LessonRepository repo) {
        this.repo = repo;
    }

    public List<Lesson> getByCourse(Long courseId) {
        return repo.findByCourseId(courseId);
    }
}
