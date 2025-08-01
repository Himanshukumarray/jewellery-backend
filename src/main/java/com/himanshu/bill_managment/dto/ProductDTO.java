package com.himanshu.bill_managment.dto;

import java.util.List;

public class ProductDTO {
    private String name;
    private Long categoryId;
    private List<MaterialUsageDTO> materialsUsed;

    // --- Getters and Setters ---

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public List<MaterialUsageDTO> getMaterialsUsed() {
        return materialsUsed;
    }

    public void setMaterialsUsed(List<MaterialUsageDTO> materialsUsed) {
        this.materialsUsed = materialsUsed;
    }
}
