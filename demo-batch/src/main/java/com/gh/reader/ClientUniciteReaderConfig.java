package com.gh.reader;




import com.gh.constant.BatchConstants;
import com.gh.dto.ClientUniciteCsv;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

/**
 * Configuration du Reader CSV.
 */
@Configuration
public class ClientUniciteReaderConfig {

    @Bean
    public FlatFileItemReader<ClientUniciteCsv> reader() {

        return new FlatFileItemReaderBuilder<ClientUniciteCsv>()
                .name("clientUniciteReader")
                .resource(new ClassPathResource(BatchConstants.CSV_PATH))
                .delimited()
                .names("clientId","firstName","lastName","email","country")
                .targetType(ClientUniciteCsv.class)
                .build();
    }
}
