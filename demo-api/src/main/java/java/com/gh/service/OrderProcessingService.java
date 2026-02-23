package java.com.gh.service;



import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.com.gh.model.Order;
import java.com.gh.repository.OrderRepository;

@Service
@RequiredArgsConstructor
// Couche métier
public class OrderProcessingService {

    public OrderProcessingService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    private OrderRepository orderRepository;

    public void process(Order order) {


        orderRepository.save(order);

        // Simulation traitement
        System.out.println("Traitement de la commande : " + order);

        // Ici on pourrait :
        // - Sauvegarder en base
        // - Appeler un autre service
        // - Produire un autre event
    }
}