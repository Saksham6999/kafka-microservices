package com.example.paymentservice.kafka;

import com.example.paymentservice.model.PaymentEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.kafka.core.KafkaTemplate;

import java.util.UUID;

@Service
public class PaymentListener {

  private final KafkaTemplate<String, Object> kafkaTemplate;
  private final String paymentTopic;

  public PaymentListener(KafkaTemplate<String, Object> kafkaTemplate, org.springframework.core.env.Environment env) {
    this.kafkaTemplate = kafkaTemplate;
    this.paymentTopic = env.getProperty("kafka.topic.payment-status","payment-status");
  }

  @KafkaListener(topics = "${kafka.topic.order-created:order-created}", groupId = "payment-service-group")
  public void onOrderCreated(Object payload) {
    try {
      // Simulate payment processing delay
      Thread.sleep(300);
    } catch (InterruptedException ignored) {}

    String orderId = extractOrderId(payload);
    System.out.printf("PaymentService: Processing payment for order %s%n", orderId);
    
    PaymentEvent event = PaymentEvent.builder()
            .orderId(orderId)
            .paymentStatus("SUCCESS")
            .transactionId(UUID.randomUUID().toString())
            .build();

    kafkaTemplate.send(paymentTopic, orderId, event);
    System.out.printf("PaymentService: Payment SUCCESS for order %s (txn: %s)%n", orderId, event.getTransactionId());
  }

  private String extractOrderId(Object payload) {
    if (payload instanceof java.util.Map map && map.get("orderId") != null) {
      return map.get("orderId").toString();
    }
    return java.util.UUID.randomUUID().toString();
  }
}

