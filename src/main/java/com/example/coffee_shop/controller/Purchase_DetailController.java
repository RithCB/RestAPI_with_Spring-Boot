package com.example.coffee_shop.controller;

import com.example.coffee_shop.model.Purchase_Detail;
import com.example.coffee_shop.service.Purchase_DetailService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase-details")
public class Purchase_DetailController {

    private final Purchase_DetailService purchaseDetailService;

    public Purchase_DetailController(Purchase_DetailService purchaseDetailService) {
        this.purchaseDetailService = purchaseDetailService;
    }

    @GetMapping
    public List<Purchase_Detail> getAllPurchaseDetails() {
        return purchaseDetailService.getAllPurchaseDetails();
    }

    @GetMapping("/{id}")
    public Purchase_Detail getPurchaseDetailById(@PathVariable Long id) {
        return purchaseDetailService.getPurchaseDetailById(id)
                .orElseThrow(() -> new RuntimeException("Purchase_Detail not found"));
    }

    @PostMapping
    public Purchase_Detail createPurchaseDetail(@RequestBody Purchase_Detail purchaseDetail) {
        return purchaseDetailService.createPurchaseDetail(purchaseDetail);
    }

    @PutMapping("/{id}")
    public Purchase_Detail updatePurchaseDetail(@PathVariable Long id, @RequestBody Purchase_Detail purchaseDetail) {
        return purchaseDetailService.updatePurchaseDetail(id, purchaseDetail);
    }

    @DeleteMapping("/{id}")
    public void deletePurchaseDetail(@PathVariable Long id) {
        purchaseDetailService.deletePurchaseDetail(id);
    }
}
