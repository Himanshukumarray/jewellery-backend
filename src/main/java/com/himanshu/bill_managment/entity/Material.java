package com.himanshu.bill_managment.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Material {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double quantity;
    private String unit;

    public Long getId() {
        return id;
    }
    public String getName(){
        return name;
    }
    public Double getQuantity(){
        return quantity;
    }
    public String getUnit(){
        return unit;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setQuantity(Double quantity){
        this.quantity = quantity;
    }
    public void setUnit(String unit){
        this.unit = unit;
    }

}
