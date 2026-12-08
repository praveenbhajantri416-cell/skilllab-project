package com.skilllab.backend.controller;

import com.skilllab.backend.entity.Batch;
import com.skilllab.backend.repository.BatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/batches")
@CrossOrigin(origins = "*")
public class BatchController {

    @Autowired
    private BatchRepository batchRepository;

    @GetMapping
    public List<Batch> getAllBatches() {
        return batchRepository.findAll();
    }

    @PostMapping
    public Batch createBatch(@RequestBody Batch batch) {
        return batchRepository.save(batch);
    }

    @PutMapping("/{id}")
    public Batch updateBatch(@PathVariable Long id, @RequestBody Batch batchDetails) {
        Batch batch = batchRepository.findById(id).orElseThrow();
        batch.setBatchCode(batchDetails.getBatchCode());
        batch.setCourse(batchDetails.getCourse());
        batch.setTrainer(batchDetails.getTrainer());
        batch.setStartDate(batchDetails.getStartDate());
        batch.setEndDate(batchDetails.getEndDate());
        batch.setCapacity(batchDetails.getCapacity());
        batch.setStatus(batchDetails.getStatus());
        return batchRepository.save(batch);
    }
}