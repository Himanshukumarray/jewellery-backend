package com.himanshu.bill_managment.repository;

import com.himanshu.bill_managment.entity.BillEntity;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface BillRepository extends JpaRepository<BillEntity,Integer> {

}

