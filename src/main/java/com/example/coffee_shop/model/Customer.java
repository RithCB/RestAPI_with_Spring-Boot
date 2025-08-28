package com.example.coffee_shop.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "dbl_Customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Customer_ID")
    @JsonProperty("id")
    private Long customerId;

    @Column(name = "First_Name")
    @JsonProperty("first_name")
    private String firstName;

    @Column(name = "Last_Name")
    @JsonProperty("last_name")
    private String lastName;

    @Column(name = "Gender")
    @JsonProperty("gender")
    private String gender;

    @Column(name = "Phone")
    @JsonProperty("phone")
    private String phone;

    @Column(name = "Address")
    @JsonProperty("address")
    private String address;

    // Default constructor
    public Customer() {}

    // Full constructor
    public Customer(Long customerId, String firstName, String lastName, String gender, String phone, String address) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
    }

    // Getters and setters
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
