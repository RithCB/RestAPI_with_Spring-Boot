package com.example.coffee_shop.service;

import com.example.coffee_shop.model.Purchase;
import com.example.coffee_shop.repository.PurchaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseService {

    private final PurchaseRepository purchaseRepository;

    public PurchaseService(PurchaseRepository purchaseRepository) {
        this.purchaseRepository = purchaseRepository;
    }


    public List<Purchase> getAllPurchases() {
        return purchaseRepository.findAll();
    }


    public Optional<Purchase> getPurchaseById(Long id) {
        return purchaseRepository.findById(id);
    }


    public Purchase createPurchase(Purchase purchase) {
        return purchaseRepository.save(purchase);
    }


    public Purchase updatePurchase(Long id, Purchase purchaseInput) {
        return purchaseRepository.findById(id)
                .map(purchaseFromDb -> {
                    purchaseFromDb.setPurchase_Date(purchaseInput.getPurchase_Date());
                    purchaseFromDb.setOwner_ID(purchaseInput.getOwner_ID());
                    purchaseFromDb.setTotal_Amount(purchaseInput.getTotal_Amount());
                    return purchaseRepository.save(purchaseFromDb);
                })
                .orElseThrow(() -> new RuntimeException("Purchase not found"));
    }


    public void deletePurchase(Long id) {
        purchaseRepository.deleteById(id);
    }
}
