package com.example.hms.controller;


import com.example.hms.models.Bill;
import com.example.hms.service.seviceImplementation.BillServiceImplementation;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bill")
@AllArgsConstructor

public class BillController {

    private final BillServiceImplementation billService;


    @PostMapping
    public Bill addNewBill(Bill bill){return billService.addNewBill(bill);}

    @GetMapping
    public List<Bill> getAllBills(){
        return billService.getAllBills();
    }

    @GetMapping("/by/{id}")
    public Bill getBillById(@PathVariable Long id){
        return billService.getBillById(id);
    }

    @DeleteMapping("/byId/{id}")
    public ResponseEntity<Bill> deleteBillBYId( @PathVariable Long id){
        return  billService.deleteBillBYId(id);
    }

    @PutMapping("/by/{id}")
    public ResponseEntity<Bill> updateBillById(@PathVariable Long id,
    @RequestBody Bill updatedBill){
        return billService.updateBillById(id,updatedBill);
    }
}
