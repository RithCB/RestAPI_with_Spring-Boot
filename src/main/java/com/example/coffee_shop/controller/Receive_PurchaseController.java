package com.example.coffee_shop.controller;

import com.example.coffee_shop.model.Receive_Purchase;
import com.example.coffee_shop.service.Receive_PurchaseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/receive-purchases")
public class Receive_PurchaseController {

    private final Receive_PurchaseService receivePurchaseService;

    public Receive_PurchaseController(Receive_PurchaseService receivePurchaseService) {
        this.receivePurchaseService = receivePurchaseService;
    }

    @GetMapping
    public List<Receive_Purchase> getAllReceivePurchases() {
        return receivePurchaseService.getAllReceivePurchases();
    }

    @GetMapping("/{id}")
    public Receive_Purchase getReceivePurchaseById(@PathVariable Integer id) {
        return receivePurchaseService.getReceivePurchaseById(id)
                .orElseThrow(() -> new RuntimeException("Receive_Purchase not found"));
    }

    @PostMapping
    public Receive_Purchase createReceivePurchase(@RequestBody Receive_Purchase receivePurchase) {
        return receivePurchaseService.createReceivePurchase(receivePurchase);
    }

    @PutMapping("/{id}")
    public Receive_Purchase updateReceivePurchase(@PathVariable Integer id, @RequestBody Receive_Purchase receivePurchase) {
        return receivePurchaseService.updateReceivePurchase(id, receivePurchase);
    }

    @DeleteMapping("/{id}")
    public void deleteReceivePurchase(@PathVariable Integer id) {
        receivePurchaseService.deleteReceivePurchase(id);
    }
}
