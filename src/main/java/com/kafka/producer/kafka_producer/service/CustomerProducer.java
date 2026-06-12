package com.kafka.producer.kafka_producer.service;

import com.kafka.producer.kafka_producer.dto.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerProducer {

    private final KafkaTemplate<String, Customer> kafkaTemplate;

    @Value("${app.kafka.topic}")
    private String topic;

    public void publish(Customer customer) {
        kafkaTemplate.send(topic, customer);
    }
}
