package com.kafka.producer.kafka_producer.dto;

public record Customer(
        Long id,
        String name,
        String email,
        String city
) {}
