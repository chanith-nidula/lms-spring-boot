package com.chanith.Learning.Management.System.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "Lesson")
public class Lesson {
    @Id
    int id;
    String title;
    String content;
    @ManyToOne
    @JoinColumn(name = "course_id")
    Course course;

    public Lesson() {
    }

    public Lesson(int id, String title, String content, Course course) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.course = course;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
