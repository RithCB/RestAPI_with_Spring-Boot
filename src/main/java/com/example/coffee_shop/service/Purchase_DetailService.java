package com.example.coffee_shop.service;

import com.example.coffee_shop.model.Purchase_Detail;
import com.example.coffee_shop.repository.Purchase_DetailRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Purchase_DetailService {

    private final Purchase_DetailRepository purchaseDetailRepository;

    public Purchase_DetailService(Purchase_DetailRepository purchaseDetailRepository) {
        this.purchaseDetailRepository = purchaseDetailRepository;
    }

    public List<Purchase_Detail> getAllPurchaseDetails() {
        return purchaseDetailRepository.findAll();
    }

    public Optional<Purchase_Detail> getPurchaseDetailById(Long id) {
        return purchaseDetailRepository.findById(id);
    }

    public Purchase_Detail createPurchaseDetail(Purchase_Detail purchaseDetail) {
        return purchaseDetailRepository.save(purchaseDetail);
    }

    public Purchase_Detail updatePurchaseDetail(Long id, Purchase_Detail purchaseDetailInput) {
        return purchaseDetailRepository.findById(id)
                .map(detail -> {
                    detail.setPurchaseDetailcol(purchaseDetailInput.getPurchaseDetailcol());
                    detail.setPurchaseId(purchaseDetailInput.getPurchaseId());
                    detail.setQty(purchaseDetailInput.getQty());
                    detail.setPrice(purchaseDetailInput.getPrice());
                    return purchaseDetailRepository.save(detail);
                })
                .orElseThrow(() -> new RuntimeException("Purchase_Detail not found"));
    }

    public void deletePurchaseDetail(Long id) {
        purchaseDetailRepository.deleteById(id);
    }
}
