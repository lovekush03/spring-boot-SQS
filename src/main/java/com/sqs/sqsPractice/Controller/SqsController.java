package com.sqs.sqsPractice.Controller;

import io.awspring.cloud.sqs.annotation.SqsListener;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sqs")
public class SqsController {

    @Value("${spring.cloud.aws.end-point.uri}")
    private String endpoint;

    private SqsTemplate sqsTemplate;

    public SqsController(SqsTemplate sqsTemplate){
        this.sqsTemplate = sqsTemplate;
    }

    @GetMapping("/{msg}")
    public void putMessageInQueue(@PathVariable("msg") String message){
        sqsTemplate.send(endpoint, MessageBuilder.withPayload(message).build());
    }

    @SqsListener("SQS-Queue-Springboot")
    public void getMessageFromQueue(String message){
        System.out.println(message);
    }
}
