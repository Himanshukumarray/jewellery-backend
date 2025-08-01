package com.himanshu.bill_managment.dto;

public class MaterialUsageDTO {
    private Long materialId;
    private Double quantityUsed;

    // --- Getters and Setters ---

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public Double getQuantityUsed() {
        return quantityUsed;
    }

    public void setQuantityUsed(Double quantityUsed) {
        this.quantityUsed = quantityUsed;
    }
}
