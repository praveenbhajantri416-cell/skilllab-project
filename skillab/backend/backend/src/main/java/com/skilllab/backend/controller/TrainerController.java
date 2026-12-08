package com.skilllab.backend.controller;

import com.skilllab.backend.entity.Trainer;
import com.skilllab.backend.repository.TrainerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trainers")
@CrossOrigin(origins = "*")
public class TrainerController {

    @Autowired
    private TrainerRepository trainerRepository;

    @GetMapping
    public List<Trainer> getAllTrainers() {
        return trainerRepository.findAll();
    }

    @PostMapping
    public Trainer createTrainer(@RequestBody Trainer trainer) {
        return trainerRepository.save(trainer);
    }

    @PutMapping("/{id}")
    public Trainer updateTrainer(@PathVariable Long id, @RequestBody Trainer trainerDetails) {
        Trainer trainer = trainerRepository.findById(id).orElseThrow();
        trainer.setTrainerCode(trainerDetails.getTrainerCode());
        trainer.setFullName(trainerDetails.getFullName());
        trainer.setEmail(trainerDetails.getEmail());
        trainer.setPhone(trainerDetails.getPhone());
        trainer.setActive(trainerDetails.isActive());
        return trainerRepository.save(trainer);
    }

    @DeleteMapping("/{id}")
    public void deleteTrainer(@PathVariable Long id) {
        Trainer trainer = trainerRepository.findById(id).orElseThrow();
        trainer.setActive(false); // Soft delete
        trainerRepository.save(trainer);
    }
}