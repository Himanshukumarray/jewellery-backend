package com.himanshu.bill_managment.service;

import com.himanshu.bill_managment.entity.Material;
import com.himanshu.bill_managment.repository.MaterialRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaterialService {

    private final MaterialRepository materialRepository;

    public MaterialService(MaterialRepository materialRepository) {
        this.materialRepository = materialRepository;
    }

    public Material addMaterial(Material material) {
        return materialRepository.save(material);
    }

    public List<Material> getAllMaterials() {
        return materialRepository.findAll();
    }

    public Material getMaterialById(Long id) {
        return materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material not found"));
    }

    public Material updateMaterial(Long id, Material updatedMaterial) {
        Material material = getMaterialById(id);
        material.setName(updatedMaterial.getName());
        material.setQuantity(updatedMaterial.getQuantity());
        material.setUnit(updatedMaterial.getUnit());
        return materialRepository.save(material);
    }

    public void deleteMaterial(Long id) {
        materialRepository.deleteById(id);
    }
}
