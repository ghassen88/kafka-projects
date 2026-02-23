package com.gh.demo.kafka.consumer;


import com.gh.demo.model.Order;
import com.gh.demo.service.OrderProcessingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service

// Composant Spring
public class OrderConsumer {

    @Autowired
    private final OrderProcessingService processingService;

    public OrderConsumer(OrderProcessingService processingService) {
        this.processingService = processingService;
    }

    @KafkaListener(topics = "orders", groupId = "order-group")
    public void consume(Order order) {
        System.out.println("Order reçu : " + order);
        processingService.process(order);
    }


   /* @KafkaListener(topics = "orders", groupId = "order-group")
    // Écoute le topic "orders"
    // Fait partie du consumer group "order-group"
    public void consume(Order order) {

        System.out.println("Message reçu : " + order);
        // Log simple

        processingService.process(order);
        // Appel logique métier
    }*/
}