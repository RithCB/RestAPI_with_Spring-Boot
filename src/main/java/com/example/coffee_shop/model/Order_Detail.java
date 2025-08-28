package com.example.coffee_shop.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name ="tbl_order_Detail")

public class Order_Detail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Order_Detail_ID")
    @JsonProperty("order_Detail_id")
    private Long order_Detail_ID;

    @Column(name ="Product_ID")
    @JsonProperty("productID")
    private Integer product_ID;

    @Column(name ="Qty")
    @JsonProperty("qty")
    private Integer Qty;

    @Column(name ="Price")
    @JsonProperty("price")
    private String Price;  // remove static

    public Order_Detail() {}

    public Order_Detail(Long order_Detail_ID, Integer product_ID, Integer Qty, String Price) {
        this.order_Detail_ID = order_Detail_ID;
        this.product_ID = product_ID;
        this.Qty = Qty;
        this.Price = Price;
    }

    public Long getOrder_Detail_ID() {
        return order_Detail_ID;
    }

    public void setOrder_Detail_ID(Long order_Detail_ID) {
        this.order_Detail_ID = order_Detail_ID;
    }

    public Integer getProduct_ID() {
        return product_ID;
    }

    public void setProduct_ID(Integer product_ID) {
        this.product_ID = product_ID;
    }

    public Integer getQty() {
        return Qty;
    }

    public void setQty(Integer qty) {
        this.Qty = qty;
    }

    public String getPrice() {
        return Price;
    }

    public void setPrice(String Price) {
        this.Price = Price;
    }
}
