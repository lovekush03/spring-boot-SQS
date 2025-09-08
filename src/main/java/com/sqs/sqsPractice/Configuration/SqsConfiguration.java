package com.sqs.sqsPractice.Configuration;

import io.awspring.cloud.sqs.operations.SqsTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

@Configuration
public class SqsConfiguration {
    @Bean
    public SqsTemplate sqsTemplate(SqsAsyncClient client){
        return SqsTemplate.newTemplate(client);
    }
}
