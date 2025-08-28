package com.example.coffee_shop.model;


import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tbl_payment")
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Payment_ID")
    @JsonProperty("payment_ID")
    private Long Payment_ID;

    @Column(name = "Payment_Date")
    @JsonProperty("payment_Date")
    private LocalDate Payment_Date;

    @Column(name = "Order_ID")
    @JsonProperty("order_ID")
    private Long Order_ID;

    @Column(name = "Amount")
    @JsonProperty("amount")
    private Double Amount;

    @Column(name = "Status")
    @JsonProperty("status")
    private String Status;

    @Column(name = "Employee_ID")
    @JsonProperty("employee_ID")
    private Long Employee_ID;

    @Column(name = "Pay_by")
    @JsonProperty("pay_by")
    private String Pay_by;

    @Column(name = "Currency")
    @JsonProperty("currency")
    private String Currency;

    public Payment() {}

    public Payment(Long Payment_ID, LocalDate Payment_Date, Long Order_ID, Double Amount,
                   String Status, Long Employee_ID, String Pay_by, String Currency) {
        this.Payment_ID = Payment_ID;
        this.Payment_Date = Payment_Date;
        this.Order_ID = Order_ID;
        this.Amount = Amount;
        this.Status = Status;
        this.Employee_ID = Employee_ID;
        this.Pay_by = Pay_by;
        this.Currency = Currency;
    }

    public Long getPayment_ID() {
        return Payment_ID;
    }

    public void setPayment_ID(Long Payment_ID) {
        this.Payment_ID = Payment_ID;
    }

    public LocalDate getPayment_Date() {
        return Payment_Date;
    }

    public void setPayment_Date(LocalDate Payment_Date) {
        this.Payment_Date = Payment_Date;
    }

    public Long getOrder_ID() {
        return Order_ID;
    }

    public void setOrder_ID(Long Order_ID) {
        this.Order_ID = Order_ID;
    }

    public Double getAmount() {
        return Amount;
    }

    public void setAmount(Double Amount) {
        this.Amount = Amount;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }

    public Long getEmployee_ID() {
        return Employee_ID;
    }

    public void setEmployee_ID(Long Employee_ID) {
        this.Employee_ID = Employee_ID;
    }

    public String getPay_by() {
        return Pay_by;
    }

    public void setPay_by(String Pay_by) {
        this.Pay_by = Pay_by;
    }

    public String getCurrency() {
        return Currency;
    }

    public void setCurrency(String Currency) {
        this.Currency = Currency;
    }
}

