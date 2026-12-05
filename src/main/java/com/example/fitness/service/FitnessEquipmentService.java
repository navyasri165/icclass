
package com.example.fitness.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.fitness.entity.FitnessEquipment;
import com.example.fitness.dao.FitnessEquipmentDAO;

public interface FitnessEquipmentService {

    FitnessEquipment addEquipment(FitnessEquipment equipment);

    List<FitnessEquipment> getAllEquipment();

    FitnessEquipment getEquipmentById(Long id);

    FitnessEquipment updateEquipment(Long id, FitnessEquipment equipment);

    void deleteEquipment(Long id);
}

@Service
class FitnessEquipmentServiceImpl implements FitnessEquipmentService {

    @Autowired
    private FitnessEquipmentDAO dao;

    @Override
    public FitnessEquipment addEquipment(FitnessEquipment equipment) {

        if (dao.existsByEquipmentCode(equipment.getEquipmentCode())) {
            throw new RuntimeException("Equipment code already exists");
        }

        return dao.save(equipment);
    }

    @Override
    public List<FitnessEquipment> getAllEquipment() {
        return dao.findAll();
    }

    @Override
    public FitnessEquipment getEquipmentById(Long id) {

        return dao.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Equipment not found with ID: " + id));
    }

    @Override
    public FitnessEquipment updateEquipment(Long id, FitnessEquipment equipment) {

        FitnessEquipment existing = getEquipmentById(id);

        if (!existing.getEquipmentCode().equals(equipment.getEquipmentCode())
                && dao.existsByEquipmentCode(equipment.getEquipmentCode())) {
            throw new RuntimeException("Equipment code already exists");
        }

        existing.setEquipmentName(equipment.getEquipmentName());
        existing.setEquipmentCategory(equipment.getEquipmentCategory());
        existing.setBrand(equipment.getBrand());
        existing.setEquipmentCode(equipment.getEquipmentCode());
        existing.setRentalPricePerDay(equipment.getRentalPricePerDay());
        existing.setAvailableQuantity(equipment.getAvailableQuantity());
        existing.setEquipmentCondition(equipment.getEquipmentCondition());
        existing.setAvailabilityStatus(equipment.getAvailabilityStatus());

        return dao.save(existing);
    }

    @Override
    public void deleteEquipment(Long id) {

        getEquipmentById(id);
        dao.deleteById(id);
    }
}
