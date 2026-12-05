
package com.example.fitness.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.fitness.entity.FitnessEquipment;
import com.example.fitness.repository.FitnessEquipmentRepository;

// DAO Interface
public interface FitnessEquipmentDAO {

    FitnessEquipment save(FitnessEquipment equipment);

    List<FitnessEquipment> findAll();

    Optional<FitnessEquipment> findById(Long id);

    void deleteById(Long id);

    boolean existsByEquipmentCode(String equipmentCode);
}

// DAO Implementation
@Repository
class FitnessEquipmentDAOImpl implements FitnessEquipmentDAO {

    @Autowired
    private FitnessEquipmentRepository repository;

    @Override
    public FitnessEquipment save(FitnessEquipment equipment) {
        return repository.save(equipment);
    }

    @Override
    public List<FitnessEquipment> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<FitnessEquipment> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existsByEquipmentCode(String equipmentCode) {
        return repository.existsByEquipmentCode(equipmentCode);
    }
}
