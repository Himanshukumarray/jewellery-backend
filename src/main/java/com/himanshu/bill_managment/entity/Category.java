package com.himanshu.bill_managment.entity;

import jakarta.persistence.*;

import javax.annotation.processing.Generated;
@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
    @Column(unique = true) // Ensures no duplicate category name
    private String name;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
