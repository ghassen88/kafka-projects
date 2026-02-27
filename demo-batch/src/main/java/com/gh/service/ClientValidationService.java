package com.gh.service;




import com.gh.dto.ClientUniciteCsv;
import org.springframework.stereotype.Service;

/**
 * Contient la logique métier de validation.
 */
@Service
public class ClientValidationService {

    public void validate(ClientUniciteCsv client) {

        // Vérifie que clientId n’est pas vide
        if (client.getClientId() == null || client.getClientId().isBlank()) {
            throw new RuntimeException("ClientId manquant");
        }

        // Vérifie que l’email contient "@"
        if (client.getEmail() == null || !client.getEmail().contains("@")) {
            throw new RuntimeException("Email invalide");
        }
    }
}