package com.himanshu.bill_managment.controller;

import com.himanshu.bill_managment.entity.BillEntity;
import com.himanshu.bill_managment.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")


@RestController
@RequestMapping("/api/items")
public class BillController {

    @Autowired
    private BillService billService;

    //Add a new item
    @PostMapping
    public BillEntity addItem(@RequestBody BillEntity item) {
        return billService.addItem(item);
    }

    @GetMapping
    public List<BillEntity> getAllItems(){
        return billService.getAllItems();
    }

    @GetMapping("/{id}")
    public BillEntity getItemById(@PathVariable int id){
        return billService.getItemById(id);
    }

    @PutMapping("/{id}")
    public BillEntity updateItem(@PathVariable int id, @RequestBody BillEntity item) {
        return billService.updateItem(id, item);
    }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable int id) {
        billService.deleteItem(id);
    }
}
