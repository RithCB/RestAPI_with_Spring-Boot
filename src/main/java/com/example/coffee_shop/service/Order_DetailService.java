package com.example.coffee_shop.service;


import com.example.coffee_shop.model.Order_Detail;

import com.example.coffee_shop.repository.Order_DetailRepository;
import org.springframework.stereotype.Service; 
import java.util.List;
import java.util.Optional;
@Service 
public class Order_DetailService {
    public final Order_DetailRepository order_DetailRepository;
    public Order_DetailService(Order_DetailRepository order_DetailRepository) {
        this.order_DetailRepository = order_DetailRepository;
    }
    public List<Order_Detail> getAllOrder_Detail() {
        return order_DetailRepository.findAll();
    }
    public Optional<Order_Detail> getAllOrder_DetailById(Long OrderDetailId) {
        return order_DetailRepository.findById(OrderDetailId);
    }
    public Order_Detail createOrder_Detail(Order_Detail Order_Detail) {
        return  order_DetailRepository.save(Order_Detail);
    }

    public Order_Detail updateOrder_Detail(Long id, Order_Detail orderDetailInput) {
        return order_DetailRepository.findById(id)
                .map(orderDetailFromDb -> {
                    orderDetailFromDb.setProduct_ID(orderDetailInput.getProduct_ID());
                    orderDetailFromDb.setQty(orderDetailInput.getQty());
                    orderDetailFromDb.setPrice(orderDetailInput.getPrice());  // <-- call on object

                    return order_DetailRepository.save(orderDetailFromDb);
                })
                .orElseThrow(() -> new RuntimeException("Order_Detail not found"));
    }


    public void deleteOrderDetail(Long orderDetailId) {
        order_DetailRepository.deleteById(orderDetailId);
    }
    
}
