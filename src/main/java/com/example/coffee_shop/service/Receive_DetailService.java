package com.example.coffee_shop.service;

import com.example.coffee_shop.model.Receive_Detail;
import com.example.coffee_shop.repository.Receive_DetailRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Receive_DetailService {

    private final Receive_DetailRepository receiveDetailRepository;

    public Receive_DetailService(Receive_DetailRepository receiveDetailRepository) {
        this.receiveDetailRepository = receiveDetailRepository;
    }

    public List<Receive_Detail> getAllReceiveDetails() {
        return receiveDetailRepository.findAll();
    }

    public Optional<Receive_Detail> getReceiveDetailById(Long id) {
        return receiveDetailRepository.findById(id);
    }

    public Receive_Detail createReceiveDetail(Receive_Detail receiveDetail) {
        return receiveDetailRepository.save(receiveDetail);
    }

    public Receive_Detail updateReceiveDetail(Long id, Receive_Detail receiveDetailInput) {
        return receiveDetailRepository.findById(id)
                .map(detail -> {
                    detail.setRecieveId(receiveDetailInput.getRecieveId());
                    detail.setPurchaseDetailId(receiveDetailInput.getPurchaseDetailId());
                    detail.setProductId(receiveDetailInput.getProductId());
                    detail.setQty(receiveDetailInput.getQty());
                    return receiveDetailRepository.save(detail);
                })
                .orElseThrow(() -> new RuntimeException("Receive_Detail not found"));
    }

    public void deleteReceiveDetail(Long id) {
        receiveDetailRepository.deleteById(id);
    }
}
