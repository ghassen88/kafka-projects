package com.gh.mapper;







import com.gh.dto.ClientUniciteCsv;
import com.gh.model.ClientUnicite;
import org.springframework.stereotype.Component;

/**
 * Responsable uniquement du mapping DTO → Entity.
 */
@Component
public class ClientUniciteMapper {

    public ClientUnicite toEntity(ClientUniciteCsv dto) {

        // Transformation des données CSV en entité JPA
        return ClientUnicite.builder()
                .clientId(dto.getClientId())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .country(dto.getCountry())
                .build();
    }
}
