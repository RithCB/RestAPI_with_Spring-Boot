package com.example.coffee_shop.service;

import com.example.coffee_shop.model.Receive_Purchase;
import com.example.coffee_shop.repository.Receive_PurchaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Receive_PurchaseService {

    private final Receive_PurchaseRepository receivePurchaseRepository;

    public Receive_PurchaseService(Receive_PurchaseRepository receivePurchaseRepository) {
        this.receivePurchaseRepository = receivePurchaseRepository;
    }

    public List<Receive_Purchase> getAllReceivePurchases() {
        return receivePurchaseRepository.findAll();
    }

    public Optional<Receive_Purchase> getReceivePurchaseById(Integer id) {
        return receivePurchaseRepository.findById(id);
    }

    public Receive_Purchase createReceivePurchase(Receive_Purchase receivePurchase) {
        return receivePurchaseRepository.save(receivePurchase);
    }

    public Receive_Purchase updateReceivePurchase(Integer id, Receive_Purchase receivePurchaseInput) {
        return receivePurchaseRepository.findById(id)
                .map(receivePurchaseFromDb -> {
                    receivePurchaseFromDb.setReceiveDate(receivePurchaseInput.getReceiveDate());
                    receivePurchaseFromDb.setPurchaseId(receivePurchaseInput.getPurchaseId());
                    receivePurchaseFromDb.setOwnerId(receivePurchaseInput.getOwnerId());
                    return receivePurchaseRepository.save(receivePurchaseFromDb);
                })
                .orElseThrow(() -> new RuntimeException("Receive_Purchase not found"));
    }

    public void deleteReceivePurchase(Integer id) {
        receivePurchaseRepository.deleteById(id);
    }
}
