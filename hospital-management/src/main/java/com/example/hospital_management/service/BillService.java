package com.example.hospital_management.service;

import com.example.hospital_management.model.Bill;
import com.example.hospital_management.repository.BillRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillService {

    private final BillRepository billRepository;

    public BillService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Bill getBillById(Long id) {
        return billRepository.findById(id).orElse(null);
    }

    public Bill createBill(Bill bill) {
        return billRepository.save(bill);
    }

    public Bill updateBill(Long id, Bill updated) {
        return billRepository.findById(id).map(existing -> {
            existing.setPatientId(updated.getPatientId());
            existing.setAmount(updated.getAmount());
            existing.setStatus(updated.getStatus());
            return billRepository.save(existing);
        }).orElse(null);
    }

    public void deleteBill(Long id) {
        billRepository.deleteById(id);
    }
}