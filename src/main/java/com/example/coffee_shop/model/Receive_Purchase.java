package com.example.coffee_shop.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tbl_Receive_Purchase")
public class Receive_Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Receive_ID")
    @JsonProperty("receive_id")
    private Integer receiveId;

    @Column(name = "Receive_date")
    @JsonProperty("receive_date")
    private LocalDateTime receiveDate;

    @Column(name = "Purchase_ID")
    @JsonProperty("purchase_id")
    private Integer purchaseId;

    @Column(name = "Owner_ID")
    @JsonProperty("owner_id")
    private Integer ownerId;

    public Receive_Purchase() {}

    public Receive_Purchase(Integer receiveId, LocalDateTime receiveDate, Integer purchaseId, Integer ownerId) {
        this.receiveId = receiveId;
        this.receiveDate = receiveDate;
        this.purchaseId = purchaseId;
        this.ownerId = ownerId;
    }

    public Integer getReceiveId() {
        return receiveId;
    }

    public void setReceiveId(Integer receiveId) {
        this.receiveId = receiveId;
    }

    public LocalDateTime getReceiveDate() {
        return receiveDate;
    }

    public void setReceiveDate(LocalDateTime receiveDate) {
        this.receiveDate = receiveDate;
    }

    public Integer getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(Integer purchaseId) {
        this.purchaseId = purchaseId;
    }

    public Integer getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Integer ownerId) {
        this.ownerId = ownerId;
    }
}
