package com.skilllab.backend.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity @Data
public class Enrolment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long enrolmentId;
    @ManyToOne @JoinColumn(name = "student_id")
    private Student student;
    @ManyToOne @JoinColumn(name = "batch_id")
    private Batch batch;
    private LocalDate enrolmentDate;
    private String status; // Enrolled, Waitlisted, Completed, Withdrawn
    private Double attendancePercentage;
    private String remarks;
}