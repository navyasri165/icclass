
package com.example.fitness.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.fitness.entity.FitnessEquipment;

@Repository
public interface FitnessEquipmentRepository
        extends JpaRepository<FitnessEquipment, Long> {

    // Check duplicate equipment code
    boolean existsByEquipmentCode(String equipmentCode);
}
