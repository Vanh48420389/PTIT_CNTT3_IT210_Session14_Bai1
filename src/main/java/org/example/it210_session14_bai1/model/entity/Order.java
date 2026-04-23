package org.example.it210_session14_bai1.model.entity;

import jakarta.persistence.*; // Spring Boot 3.x dùng jakarta thay cho javax

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "status")
    private String status;

    // Constructors
    public Order() {}
    public Order(String status) { this.status = status; }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}