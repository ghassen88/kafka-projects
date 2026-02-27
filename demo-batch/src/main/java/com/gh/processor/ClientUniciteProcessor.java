package com.gh.processor;





import com.gh.dto.ClientUniciteCsv;
import com.gh.mapper.ClientUniciteMapper;
import com.gh.model.ClientUnicite;
import com.gh.service.ClientValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

/**
 * Étape intermédiaire :
 * - Validation métier
 * - Transformation des données
 */
@Component
@RequiredArgsConstructor
public class ClientUniciteProcessor
        implements ItemProcessor<ClientUniciteCsv, ClientUnicite> {

    private final ClientValidationService validationService;
    private final ClientUniciteMapper mapper;

    @Override
    public ClientUnicite process(ClientUniciteCsv item) {

        // Validation métier
        validationService.validate(item);

        // Mapping vers entité
        return mapper.toEntity(item);
    }
}
