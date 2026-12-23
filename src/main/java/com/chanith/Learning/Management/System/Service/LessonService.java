package com.chanith.Learning.Management.System.Service;

import com.chanith.Learning.Management.System.Model.Lesson;
import com.chanith.Learning.Management.System.Repository.LessonRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LessonService {
    private final LessonRepository repo;

    public LessonService(LessonRepository repo) {
        this.repo = repo;
    }

    public List<Lesson> getByCourse(Long courseId) {
        return repo.findByCourseId(courseId);
    }

    public Optional<Lesson> getById(Long id) {
        return repo.findById(id);
    }

    public Lesson createLesson(Lesson lesson) {
        lesson.setId(null);
        return repo.save(lesson);
    }

    public void deleteLesson(Long id) {
        repo.deleteById(id);
    }
}