package com.himanshu.bill_managment.repository;

import com.himanshu.bill_managment.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {}

