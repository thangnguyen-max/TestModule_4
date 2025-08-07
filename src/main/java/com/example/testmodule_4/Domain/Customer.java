package com.example.testmodule_4.Domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long customerId;

    @NotBlank(message = "Customer name cannot be empty")
    @Column(name = "name")
    private String name;

    @Pattern(regexp = "^\\d{10,11}$", message = "Phone number must be 10 or 11 digits")
    @Column(name = "phone")
    private String phone;

    @Email(message = "Invalid email address")
    @NotBlank(message = "Email cannot be empty")
    @Column(name = "email")
    private String email;

    // Getters and Setters

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
