package com.payilagam.Thymeleaf.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String dob;
    private String dept;
    private String role;
    private LocalDateTime joinDate;

    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private AddressDetails addressDetails;

    public Employee(Long id, String name, String dob, String dept, String role, LocalDateTime joinDate) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.dept = dept;
        this.role = role;
        this.joinDate = joinDate;
    }

    public Employee() {
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public LocalDateTime getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDateTime joinDate) {
        this.joinDate = joinDate;
    }

    public AddressDetails getAddressDetails() { return addressDetails; }
    public void setAddressDetails(AddressDetails addressDetails) {
        this.addressDetails = addressDetails;
        if (addressDetails != null) {
            addressDetails.setEmployee(this);
        }
    }

    // Constructors, getters, setters
}

