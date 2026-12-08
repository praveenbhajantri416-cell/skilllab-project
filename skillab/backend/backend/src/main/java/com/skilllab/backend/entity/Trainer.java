package com.skilllab.backend.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Data
public class Trainer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long trainerId;
    private String trainerCode;
    private String fullName;
    private String email;
    private String phone;
    private boolean active = true;
}