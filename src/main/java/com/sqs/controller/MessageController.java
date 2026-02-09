package com.sqs.controller;

import io.awspring.cloud.sqs.operations.SqsTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    private final SqsTemplate sqsTemplate;

    public MessageController(SqsTemplate sqsTemplate) {
        this.sqsTemplate = sqsTemplate;
    }

    @GetMapping("/send")
    public String sendMessage(@RequestParam String message) {
        sqsTemplate.send("demo-queue", message);
        return "Message sent: " + message;
    }
}
