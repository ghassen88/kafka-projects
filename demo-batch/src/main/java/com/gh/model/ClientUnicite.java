package com.gh.model;


import jakarta.persistence.*;
import lombok.*;

/**
 * Représente la table client_unicite en base.
 */
@Entity
// Indique que cette classe est une entité JPA
@Table(name = "client_unicite")
// Nom de la table en base
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientUnicite {

    @Id
    // Clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Auto-incrément en base
    private Long id;

    private String clientId;
    private String firstName;
    private String lastName;
    private String email;
    private String country;
}