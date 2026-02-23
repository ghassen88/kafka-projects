package java.com.gh.repository;

// Package dédié à l'accès aux données (DAO)


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.com.gh.model.Order;
// Interface fournie par Spring Data pour opérations CRUD

// Import de l'entité
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // JpaRepository<Entity, TypeCléPrimaire>
    // Ici : OrderEntity et clé primaire de type Long

    // On hérite automatiquement de :
    // save()
    // findById()
    // findAll()
    // delete()
}