package com.example.coffee_shop.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tbl_Purchase_Detail")
public class Purchase_Detail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Purchase_Detail_ID")
    @JsonProperty("purchase_detail_id")
    private Long purchaseDetailId;


    @Column(name = "Purchase_Detailcol")
    @JsonProperty("purchase_detailcol")
    private Integer purchaseDetailcol;

    @Column(name = "Purchase_ID")
    @JsonProperty("purchase_id")
    private Integer purchaseId;

    @Column(name = "Qty")
    @JsonProperty("qty")
    private Integer qty;

    @Column(name = "Price", precision = 10, scale = 2)
    @JsonProperty("price")
    private BigDecimal price;

    public Purchase_Detail() {}

    public Purchase_Detail(Long purchaseDetailId, Integer purchaseDetailcol, Integer purchaseId, Integer qty, BigDecimal price) {
        this.purchaseDetailId = purchaseDetailId;
        this.purchaseDetailcol = purchaseDetailcol;
        this.purchaseId = purchaseId;
        this.qty = qty;
        this.price = price;
    }

    public Long getPurchaseDetailId() {
        return purchaseDetailId;
    }

    public void setPurchaseDetailId(Long purchaseDetailId) {
        this.purchaseDetailId = purchaseDetailId;
    }

    public Integer getPurchaseDetailcol() {
        return purchaseDetailcol;
    }

    public void setPurchaseDetailcol(Integer purchaseDetailcol) {
        this.purchaseDetailcol = purchaseDetailcol;
    }

    public Integer getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(Integer purchaseId) {
        this.purchaseId = purchaseId;
    }

    public Integer getQty() {
        return qty;
    }

    public void setQty(Integer qty) {
        this.qty = qty;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
