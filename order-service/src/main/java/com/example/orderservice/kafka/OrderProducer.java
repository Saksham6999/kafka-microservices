package com.example.orderservice.kafka;

import com.example.orderservice.model.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {
  private final KafkaTemplate<String, Object> kafkaTemplate;
  private final String topic;

  public OrderProducer(KafkaTemplate<String, Object> kafkaTemplate, org.springframework.core.env.Environment env) {
    this.kafkaTemplate = kafkaTemplate;
    this.topic = env.getProperty("kafka.topic.order-created","order-created");
  }

  public void sendOrderCreated(Order order) {
    kafkaTemplate.send(topic, order.getOrderId(), order);
  }
}

