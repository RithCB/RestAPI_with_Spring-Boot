package com.example.coffee_shop.service;

import com.example.coffee_shop.model.Payment;
import com.example.coffee_shop.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    public final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }


    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }


    public Optional<Payment> getPaymentById(Long Payment_ID) {
        return paymentRepository.findById(Payment_ID);
    }


    public Payment createPayment(Payment payment) {
        return paymentRepository.save(payment);
    }


    public Payment updatePayment(Long id, Payment paymentInput) {
        return paymentRepository.findById(id)
                .map(paymentFromDb -> {
                    paymentFromDb.setPayment_Date(paymentInput.getPayment_Date());
                    paymentFromDb.setOrder_ID(paymentInput.getOrder_ID());
                    paymentFromDb.setAmount(paymentInput.getAmount());
                    paymentFromDb.setStatus(paymentInput.getStatus());
                    paymentFromDb.setEmployee_ID(paymentInput.getEmployee_ID());
                    paymentFromDb.setPay_by(paymentInput.getPay_by());
                    paymentFromDb.setCurrency(paymentInput.getCurrency());

                    return paymentRepository.save(paymentFromDb);
                })
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }


    public void deletePayment(Long Payment_ID) {
        paymentRepository.deleteById(Payment_ID);
    }
}
