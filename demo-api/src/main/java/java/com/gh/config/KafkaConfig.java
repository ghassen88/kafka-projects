package java.com.gh.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;

@Configuration
// Indique que cette classe contient des beans de configuration
@EnableKafka
// Active le support Kafka dans Spring
public class KafkaConfig {

    // Ici on pourrait définir des beans personnalisés
    // (ProducerFactory, ConsumerFactory, KafkaTemplate, etc.)
}