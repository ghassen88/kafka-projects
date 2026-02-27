package com.gh.writer;




import com.gh.model.ClientUnicite;
import com.gh.repository.ClientUniciteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Responsable de l’écriture en base.
 */
@Component
@RequiredArgsConstructor
public class ClientUniciteWriter
        implements ItemWriter<ClientUnicite> {

    private final ClientUniciteRepository repository;


    @Override
    public void write(Chunk<? extends ClientUnicite> chunk) throws Exception {

    }
}