package com.example.coffee_shop.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "dbl_Owner")
public class Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Owner_ID")
    @JsonProperty("owner_id")
    private Long ownerId;

    @Column(name = "First_Name")
    @JsonProperty("first_name")
    private String firstName;

    @Column(name = "Last_Name")
    @JsonProperty("last_name")
    private String lastName;

    @Column(name = "Gender")
    @JsonProperty("gender")
    private String gender;

    @Column(name = "Position")
    @JsonProperty("position")
    private String position;


    @Column(name = "Phone")
    @JsonProperty("phone")
    private String phone;

    @Column(name = "Address")
    @JsonProperty("address")
    private String address;

    public Owner(){

    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }


    public Owner(Long ownerId, String firstName, String lastName, String gender, String phone, String address, String position) {
        this.ownerId = ownerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
        this.position = position;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


}
