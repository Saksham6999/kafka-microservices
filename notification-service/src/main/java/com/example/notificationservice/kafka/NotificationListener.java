package com.example.notificationservice.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class NotificationListener {

  @KafkaListener(topics = "${kafka.topic.payment-status:payment-status}", groupId = "notification-service-group")
  public void onPaymentStatus(Object payload) {
    String orderId = "unknown";
    String status = "unknown";
    String transactionId = "unknown";
    
    if (payload instanceof Map map) {
      Object o = map.get("orderId"); 
      if (o != null) orderId = o.toString();
      Object s = map.get("paymentStatus"); 
      if (s != null) status = s.toString();
      Object t = map.get("transactionId");
      if (t != null) transactionId = t.toString();
    }
    
    // Simulate sending email/notification
    System.out.println("========================================");
    System.out.printf("📧 NotificationService: Order %s payment status: %s%n", orderId, status);
    System.out.printf("   Transaction ID: %s%n", transactionId);
    System.out.println("   (Mock email/SMS notification sent to user)");
    System.out.println("========================================");
  }
}

