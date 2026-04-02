package com.aa.payments.controller;

import com.aa.payments.model.*;
import com.aa.payments.service.AnimalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AnimalController {

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @GetMapping("/animals")
    public ResponseEntity<List<Animal>> getAnimals() {
        return ResponseEntity.ok(animalService.getAnimals());
    }

    @GetMapping("/dogs")
    public ResponseEntity<List<Dog>> getDogs() {
        return ResponseEntity.ok(animalService.getDogs());
    }

    @GetMapping("/cats")
    public ResponseEntity<List<Cat>> getCats() {
        return ResponseEntity.ok(animalService.getCats());
    }

    @GetMapping("/birds")
    public ResponseEntity<List<Bird>> getBirds() {
        return ResponseEntity.ok(animalService.getBirds());
    }

    @GetMapping("/fishes")
    public ResponseEntity<List<Fish>> getFishes() {
        return ResponseEntity.ok(animalService.getFishes());
    }
}
