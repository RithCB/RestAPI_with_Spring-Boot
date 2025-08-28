package com.example.coffee_shop.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "tbl_Receive_Detail")
public class Receive_Detail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Receive_Detail_ID")
    @JsonProperty("receive_detail_id")
    private Long receiveDetailId;

    @Column(name = "Recieve_ID")
    @JsonProperty("recieve_id")
    private Integer recieveId;

    @Column(name = "Purchase_Detail_ID")
    @JsonProperty("purchase_detail_id")
    private Integer purchaseDetailId;

    @Column(name = "Product_ID")
    @JsonProperty("product_id")
    private Integer productId;

    @Column(name = "Qty")
    @JsonProperty("qty")
    private Integer qty;

    public Receive_Detail() {}

    public Receive_Detail(Long receiveDetailId, Integer recieveId, Integer purchaseDetailId, Integer productId, Integer qty) {
        this.receiveDetailId = receiveDetailId;
        this.recieveId = recieveId;
        this.purchaseDetailId = purchaseDetailId;
        this.productId = productId;
        this.qty = qty;
    }

    public Long getReceiveDetailId() {
        return receiveDetailId;
    }

    public void setReceiveDetailId(Long receiveDetailId) {
        this.receiveDetailId = receiveDetailId;
    }

    public Integer getRecieveId() {
        return recieveId;
    }

    public void setRecieveId(Integer recieveId) {
        this.recieveId = recieveId;
    }

    public Integer getPurchaseDetailId() {
        return purchaseDetailId;
    }

    public void setPurchaseDetailId(Integer purchaseDetailId) {
        this.purchaseDetailId = purchaseDetailId;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public Integer getQty() {
        return qty;
    }

    public void setQty(Integer qty) {
        this.qty = qty;
    }
}
