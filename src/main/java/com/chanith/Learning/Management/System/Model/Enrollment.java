package com.chanith.Learning.Management.System.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity

@Table(name = "Enrollment")

public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @ManyToOne
    @JoinColumn(name = "student_id")
    User student;
    @ManyToOne
    @JoinColumn(name = "course_id")
    Course course;
    LocalDateTime enrolledAt;

    public Enrollment() {
    }

    public Enrollment(Long id, LocalDateTime enrolledAt, Course course, User student) {
        this.id = id;
        this.enrolledAt = enrolledAt;
        this.course = course;
        this.student = student;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getEnrolledAt() {
        return enrolledAt;
    }

    public void setEnrolledAt(LocalDateTime enrolledAt) {
        this.enrolledAt = enrolledAt;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public User getStudent() {
        return student;
    }

    public void setStudent(User student) {
        this.student = student;
    }
}
