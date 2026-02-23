package java.com.gh.kafka.consumer;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.com.gh.model.Order;
import java.com.gh.service.OrderProcessingService;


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