package com.kafka.producer.kafka_producer.controller;

import com.kafka.producer.kafka_producer.service.KafkaProducerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final KafkaProducerService producerService;

    public MessageController(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping
    public String publish(@RequestBody String message) {
        producerService.sendMessage(message);
        return "Message sent to Kafka: " + message;
    }
}