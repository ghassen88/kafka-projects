package java.com.gh.kafka.producer;




import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.com.gh.model.Order;


@Service
// Indique que cette classe est un composant Spring
public class OrderProducer {

    private final KafkaTemplate<String, Order> kafkaTemplate;
    // KafkaTemplate permet d’envoyer des messages vers Kafka
    // <String, Order> = clé String, valeur Order

    public OrderProducer(KafkaTemplate<String, Order> kafkaTemplate) {
        // Injection du KafkaTemplate via constructeur
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(Order order) {
        // Méthode pour envoyer un message Kafka

    /*    kafkaTemplate.send("orders",
                String.valueOf(order.getOrderId()),
                order);*/
        // "orders" = nom du topic
        // clé = orderId (garantit même partition)
        // valeur = objet Order
    }
}