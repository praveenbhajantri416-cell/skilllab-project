package com.skilllab.backend.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity @Data
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;
    private String studentCode;
    private String fullName;
    private String email;
    private String phone;
    private LocalDate registrationDate;
    private String status;
}