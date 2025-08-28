package com.example.coffee_shop.controller;

import com.example.coffee_shop.model.Receive_Detail;
import com.example.coffee_shop.service.Receive_DetailService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/receive-details")
public class Receive_DetailController {

    private final Receive_DetailService receiveDetailService;

    public Receive_DetailController(Receive_DetailService receiveDetailService) {
        this.receiveDetailService = receiveDetailService;
    }

    @GetMapping
    public List<Receive_Detail> getAllReceiveDetails() {
        return receiveDetailService.getAllReceiveDetails();
    }

    @GetMapping("/{id}")
    public Receive_Detail getReceiveDetailById(@PathVariable Long id) {
        return receiveDetailService.getReceiveDetailById(id)
                .orElseThrow(() -> new RuntimeException("Receive_Detail not found"));
    }

    @PostMapping
    public Receive_Detail createReceiveDetail(@RequestBody Receive_Detail receiveDetail) {
        return receiveDetailService.createReceiveDetail(receiveDetail);
    }

    @PutMapping("/{id}")
    public Receive_Detail updateReceiveDetail(@PathVariable Long id, @RequestBody Receive_Detail receiveDetail) {
        return receiveDetailService.updateReceiveDetail(id, receiveDetail);
    }

    @DeleteMapping("/{id}")
    public void deleteReceiveDetail(@PathVariable Long id) {
        receiveDetailService.deleteReceiveDetail(id);
    }
}
