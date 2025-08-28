package com.example.coffee_shop.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "tbl_purchase")
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Purchase_ID")
    @JsonProperty("purchase_ID")
    private Long Purchase_ID;

    @Column(name = "Purchase_Date")
    @JsonProperty("purchase_Date")
    private LocalDate Purchase_Date;

    @Column(name = "Owner_ID")
    @JsonProperty("owner_ID")
    private Long Owner_ID;

    @Column(name = "Total_Amount")
    @JsonProperty("total_Amount")
    private Double Total_Amount;

    public Purchase() {}

    public Purchase(Long Purchase_ID, LocalDate Purchase_Date, Long Owner_ID, Double Total_Amount) {
        this.Purchase_ID = Purchase_ID;
        this.Purchase_Date = Purchase_Date;
        this.Owner_ID = Owner_ID;
        this.Total_Amount = Total_Amount;
    }

    public Long getPurchase_ID() {
        return Purchase_ID;
    }

    public void setPurchase_ID(Long Purchase_ID) {
        this.Purchase_ID = Purchase_ID;
    }

    public LocalDate getPurchase_Date() {
        return Purchase_Date;
    }

    public void setPurchase_Date(LocalDate Purchase_Date) {
        this.Purchase_Date = Purchase_Date;
    }

    public Long getOwner_ID() {
        return Owner_ID;
    }

    public void setOwner_ID(Long Owner_ID) {
        this.Owner_ID = Owner_ID;
    }

    public Double getTotal_Amount() {
        return Total_Amount;
    }

    public void setTotal_Amount(Double Total_Amount) {
        this.Total_Amount = Total_Amount;
    }
}
