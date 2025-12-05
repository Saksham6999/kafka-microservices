package com.example.orderservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {
  @Id
  private String orderId;
  private String userId;
  private Double amount;
  private String status; // PENDING, PAID, FAILED

  // Constructors
  public Order() {
  }

  public Order(String orderId, String userId, Double amount, String status) {
    this.orderId = orderId;
    this.userId = userId;
    this.amount = amount;
    this.status = status;
  }

  // Getters and Setters
  public String getOrderId() {
    return orderId;
  }

  public void setOrderId(String orderId) {
    this.orderId = orderId;
  }

  public String getUserId() {
    return userId;
  }

  public void setUserId(String userId) {
    this.userId = userId;
  }

  public Double getAmount() {
    return amount;
  }

  public void setAmount(Double amount) {
    this.amount = amount;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  // Builder pattern
  public static OrderBuilder builder() {
    return new OrderBuilder();
  }

  public static class OrderBuilder {
    private String orderId;
    private String userId;
    private Double amount;
    private String status;

    public OrderBuilder orderId(String orderId) {
      this.orderId = orderId;
      return this;
    }

    public OrderBuilder userId(String userId) {
      this.userId = userId;
      return this;
    }

    public OrderBuilder amount(Double amount) {
      this.amount = amount;
      return this;
    }

    public OrderBuilder status(String status) {
      this.status = status;
      return this;
    }

    public Order build() {
      return new Order(orderId, userId, amount, status);
    }
  }
}

