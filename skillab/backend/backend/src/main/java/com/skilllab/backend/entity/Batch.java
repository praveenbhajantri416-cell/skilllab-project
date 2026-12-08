package com.skilllab.backend.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity @Data
public class Batch {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long batchId;
    private String batchCode;
    @ManyToOne @JoinColumn(name = "course_id")
    private Course course;
    @ManyToOne @JoinColumn(name = "trainer_id")
    private Trainer trainer;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer capacity;
    private String status;
}