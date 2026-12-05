
package com.example.fitness.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.fitness.entity.FitnessEquipment;
import com.example.fitness.service.FitnessEquipmentService;

@RestController
@RequestMapping("/api/fitness-equipment")
@CrossOrigin(origins = "*")
public class FitnessEquipmentController {

    @Autowired
    private FitnessEquipmentService service;

    // POST - Add new equipment
    @PostMapping
    public ResponseEntity<FitnessEquipment> addEquipment(
            @RequestBody FitnessEquipment equipment) {

        return ResponseEntity.ok(service.addEquipment(equipment));
    }

    // GET - Get all equipment
    @GetMapping
    public ResponseEntity<List<FitnessEquipment>> getAllEquipment() {

        return ResponseEntity.ok(service.getAllEquipment());
    }

    // GET - Get equipment by ID
    @GetMapping("/{id}")
    public ResponseEntity<FitnessEquipment> getEquipmentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getEquipmentById(id));
    }

    // PUT - Update equipment
    @PutMapping("/{id}")
    public ResponseEntity<FitnessEquipment> updateEquipment(
            @PathVariable Long id,
            @RequestBody FitnessEquipment equipment) {

        return ResponseEntity.ok(
                service.updateEquipment(id, equipment));
    }

    // DELETE - Delete equipment
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEquipment(
            @PathVariable Long id) {

        service.deleteEquipment(id);

        return ResponseEntity.ok("Fitness equipment deleted successfully");
    }
}
