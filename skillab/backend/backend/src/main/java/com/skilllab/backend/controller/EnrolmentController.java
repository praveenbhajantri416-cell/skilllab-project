package com.skilllab.backend.controller;

import com.skilllab.backend.entity.Enrolment;
import com.skilllab.backend.entity.Batch;
import com.skilllab.backend.repository.EnrolmentRepository;
import com.skilllab.backend.repository.BatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrolments")
@CrossOrigin(origins = "*")
public class EnrolmentController {

    @Autowired
    private EnrolmentRepository enrolmentRepository;

    @Autowired
    private BatchRepository batchRepository;

    @GetMapping
    public List<Enrolment> getAllEnrolments() {
        return enrolmentRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> createEnrolment(@RequestBody Enrolment enrolment) {
        // 1. Find the batch
        Batch batch = batchRepository.findById(enrolment.getBatch().getBatchId()).orElseThrow();

        // 2. Count how many students are currently "Enrolled" in this batch
        long currentEnrolments = enrolmentRepository.findAll().stream()
                .filter(e -> e.getBatch().getBatchId().equals(batch.getBatchId())
                        && "Enrolled".equals(e.getStatus()))
                .count();

        // 3. Business Rule: Check Capacity
        if (currentEnrolments >= batch.getCapacity()) {
            // Return a 400 Bad Request error with a custom message
            return ResponseEntity.badRequest().body("Batch is full! Cannot enroll more students.");
        }

        // 4. If there is space, save the enrolment
        enrolment.setStatus("Enrolled");
        return ResponseEntity.ok(enrolmentRepository.save(enrolment));
    }
}