package com.sqs.controller;

import com.sqs.service.SnsPublisherService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sns")
public class SnsController {

    private final SnsPublisherService snsPublisherService;

    public SnsController(SnsPublisherService snsPublisherService) {
        this.snsPublisherService = snsPublisherService;
    }

    @GetMapping("/publish")
    public String publish(@RequestParam String message) {
        return snsPublisherService.sendMessage(message);
    }
}

