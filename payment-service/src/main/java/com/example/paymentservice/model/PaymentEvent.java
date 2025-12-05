package com.example.paymentservice.model;

public class PaymentEvent {
  private String orderId;
  private String paymentStatus; // SUCCESS / FAILED
  private String transactionId;

  // Constructors
  public PaymentEvent() {
  }

  public PaymentEvent(String orderId, String paymentStatus, String transactionId) {
    this.orderId = orderId;
    this.paymentStatus = paymentStatus;
    this.transactionId = transactionId;
  }

  // Getters and Setters
  public String getOrderId() {
    return orderId;
  }

  public void setOrderId(String orderId) {
    this.orderId = orderId;
  }

  public String getPaymentStatus() {
    return paymentStatus;
  }

  public void setPaymentStatus(String paymentStatus) {
    this.paymentStatus = paymentStatus;
  }

  public String getTransactionId() {
    return transactionId;
  }

  public void setTransactionId(String transactionId) {
    this.transactionId = transactionId;
  }

  // Builder pattern
  public static PaymentEventBuilder builder() {
    return new PaymentEventBuilder();
  }

  public static class PaymentEventBuilder {
    private String orderId;
    private String paymentStatus;
    private String transactionId;

    public PaymentEventBuilder orderId(String orderId) {
      this.orderId = orderId;
      return this;
    }

    public PaymentEventBuilder paymentStatus(String paymentStatus) {
      this.paymentStatus = paymentStatus;
      return this;
    }

    public PaymentEventBuilder transactionId(String transactionId) {
      this.transactionId = transactionId;
      return this;
    }

    public PaymentEvent build() {
      return new PaymentEvent(orderId, paymentStatus, transactionId);
    }
  }
}

