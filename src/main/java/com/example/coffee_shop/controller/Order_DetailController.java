package com.example.coffee_shop.controller;

import com.example.coffee_shop.model.Order_Detail;
import com.example.coffee_shop.service.Order_DetailService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-details")
public class Order_DetailController {

    private final Order_DetailService orderDetailService;

    public Order_DetailController(Order_DetailService orderDetailService) {
        this.orderDetailService = orderDetailService;
    }


    @GetMapping
    public List<Order_Detail> getAllOrder_Detail() {
        return orderDetailService.getAllOrder_Detail();
    }


    @GetMapping("/{id}")
    public Order_Detail getOrderDetailById(@PathVariable Long id) {
        return orderDetailService.getAllOrder_DetailById(id)
                .orElseThrow(() -> new RuntimeException("Order_Detail not found"));
    }


    @PostMapping
    public Order_Detail createOrderDetail(@RequestBody Order_Detail orderDetail) {
        return orderDetailService.createOrder_Detail(orderDetail);
    }


    @PutMapping("/{id}")
    public Order_Detail updateOrderDetail(@PathVariable Long id, @RequestBody Order_Detail orderDetail) {
        return orderDetailService.updateOrder_Detail(id, orderDetail);
    }


    @DeleteMapping("/{id}")
    public void deleteOrderDetail(@PathVariable Long id) {
        orderDetailService.deleteOrderDetail(id);
    }
}
