package com.gh.config;



import com.gh.constant.BatchConstants;
import com.gh.dto.ClientUniciteCsv;
import com.gh.model.ClientUnicite;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

/**
 * Définit le Job et le Step.
 */
@Configuration
@RequiredArgsConstructor
public class BatchConfig {

    private final FlatFileItemReader<ClientUniciteCsv> reader;
    private final ItemProcessor<ClientUniciteCsv, ClientUnicite> processor;
    private final ItemWriter<ClientUnicite> writer;

    @Bean
    public Step clientUniciteStep(JobRepository jobRepository,
                                  PlatformTransactionManager transactionManager) {

        return new StepBuilder(BatchConstants.STEP_NAME, jobRepository)
                .<ClientUniciteCsv, ClientUnicite>
                        chunk(BatchConstants.CHUNK_SIZE, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public Job clientUniciteJob(JobRepository jobRepository,
                                Step clientUniciteStep) {

        return new JobBuilder(BatchConstants.JOB_NAME, jobRepository)
                .start(clientUniciteStep)
                .build();
    }
}