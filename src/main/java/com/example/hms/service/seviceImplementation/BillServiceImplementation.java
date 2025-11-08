package com.example.hms.service.seviceImplementation;

import com.example.hms.models.Bill;
import com.example.hms.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BillServiceImplementation {
    @Autowired
    public BillRepository billRepository;


    public Bill addNewBill(Bill bill){return billRepository.save(bill);}


    public List<Bill> getAllBills(){
        return billRepository.findAll();
    }

    public Bill getBillById( Long id){
        return billRepository.findById(id).orElseThrow(()->new RuntimeException("Bill Not Found !"));
    }


    public ResponseEntity<Bill> deleteBillBYId(Long id){
        return  billRepository.findById(id).map(
                (bill -> {
                    billRepository.delete(bill);
                    return ResponseEntity.ok(bill);
                })
        ).orElseGet(()->{return  ResponseEntity.notFound().build();});
    }


    public ResponseEntity<Bill> updateBillById(Long id,
                                              Bill updatedBill){
        return billRepository.findById(id).map(
                (bill ->{
                    bill.setAmount(updatedBill.getAmount());
                    bill.setDate(updatedBill.getDate());
                    bill.setStatus(updatedBill.getStatus());
                    bill.setDate(updatedBill.getDate());
                    bill.setPatient(updatedBill.getPatient());
                    billRepository.save(bill);
                    return ResponseEntity.ok(bill);
                } )
        ).orElseGet(()->{return ResponseEntity.notFound().build();});
    }
}
