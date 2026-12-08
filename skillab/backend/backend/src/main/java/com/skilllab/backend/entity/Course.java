package com.skilllab.backend.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Data
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;
    private String courseCode;
    private String title;
    private String durationHours;
    private Double fee;
    private boolean active = true;
}