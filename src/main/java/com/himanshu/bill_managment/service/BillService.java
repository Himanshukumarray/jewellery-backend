package com.himanshu.bill_managment.service;

import com.himanshu.bill_managment.entity.BillEntity;
import com.himanshu.bill_managment.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    public BillEntity addItem(BillEntity item) {
        return billRepository.save(item);
    }
    public List<BillEntity> getAllItems() {
        return billRepository.findAll();
    }

    public BillEntity getItemById(int id) {
        return billRepository.findById(id).orElse(null);
    }

    public void deleteItem(int id) {
        billRepository.deleteById(id);
    }

    public BillEntity updateItem(int id, BillEntity item) {
        Optional<BillEntity> optional = billRepository.findById(id);
        if (optional.isPresent()) {
            BillEntity existing = optional.get();
            existing.setName(item.getName());
            existing.setType(item.getType());
            existing.setWeight(item.getWeight());
            return billRepository.save(existing);
        }
        return null;
    }

}
