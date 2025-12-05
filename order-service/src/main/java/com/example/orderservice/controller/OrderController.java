package com.example.orderservice.controller;

import com.example.orderservice.kafka.OrderProducer;
import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {
  private final OrderRepository repo;
  private final OrderProducer producer;

  public OrderController(OrderRepository repo, OrderProducer producer) {
    this.repo = repo;
    this.producer = producer;
  }

  @PostMapping
  public ResponseEntity<Order> placeOrder(@RequestBody Order request) {
    String id = request.getOrderId() != null ? request.getOrderId() : UUID.randomUUID().toString();
    Order order = Order.builder()
            .orderId(id)
            .userId(request.getUserId())
            .amount(request.getAmount())
            .status("PENDING")
            .build();
    repo.save(order);
    producer.sendOrderCreated(order);
    return ResponseEntity.ok(order);
  }

  @GetMapping
  public ResponseEntity<List<Order>> getAllOrders() {
    return ResponseEntity.ok(repo.findAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Order> get(@PathVariable String id) {
    return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }
}

