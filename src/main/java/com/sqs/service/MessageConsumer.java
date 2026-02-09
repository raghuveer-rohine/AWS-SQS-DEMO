package com.sqs.service;

import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumer {

    @SqsListener("demo-queue")
    public void receiveMessage(String message) {
        System.out.println("Received: " + message);
    }

}
