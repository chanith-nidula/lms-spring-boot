package com.chanith.Learning.Management.System.Service;

import com.chanith.Learning.Management.System.Model.Enrollment;
import com.chanith.Learning.Management.System.Repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {
    private final EnrollmentRepository repo;

    public EnrollmentService(EnrollmentRepository repo) {
        this.repo = repo;
    }

    public List<Enrollment> getByStudent(Long id) {
        return repo.findByStudentId(id);
    }

    public List<Enrollment> getByCourse(Long id) {
        return repo.findByCourseId(id);
    }

}
