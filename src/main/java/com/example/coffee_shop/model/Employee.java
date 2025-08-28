package com.example.coffee_shop.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "tbl_Employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Employee_ID")
    @JsonProperty("id")
    private Long employeeId;

    @Column(name = "First_Name")
    @JsonProperty("firstName")
    private String firstName;

    @Column(name = "Last_Name")
    @JsonProperty("lastName")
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


    public Employee() {
    }


    public Employee(Long employeeId, String firstName, String lastName,
                    String gender, String position, String phone, String address) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.position = position;
        this.phone = phone;
        this.address = address;
    }


    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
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
