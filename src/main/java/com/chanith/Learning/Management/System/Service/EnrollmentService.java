package com.chanith.Learning.Management.System.Service;

import com.chanith.Learning.Management.System.Model.Enrollment;
import com.chanith.Learning.Management.System.Repository.EnrollmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EnrollmentService {
    private final EnrollmentRepository repo;

    public EnrollmentService(EnrollmentRepository repo) {
        this.repo = repo;
    }

    public List<Enrollment> getByStudent(Long studentId) {
        return repo.findByStudentId(studentId);
    }

    public List<Enrollment> getByCourse(Long courseId) {
        return repo.findByCourseId(courseId);
    }

    public Enrollment enroll(Enrollment enrollment) {
        if (repo.existsByStudentIdAndCourseId(
                enrollment.getStudent().getId(),
                enrollment.getCourse().getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Already enrolled");
        }
        enrollment.setId(null);
        return repo.save(enrollment);
    }

    public void unenroll(Long id) {
        repo.deleteById(id);
    }
}
