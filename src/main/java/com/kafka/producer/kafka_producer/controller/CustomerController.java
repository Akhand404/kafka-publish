package com.kafka.producer.kafka_producer.controller;
import com.kafka.producer.kafka_producer.dto.Customer;
import com.kafka.producer.kafka_producer.service.KafkaProducerService;
import com.kafka.producer.kafka_producer.service.CustomerProducer;
import com.opencsv.CSVReader;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.InputStreamReader;
import java.io.Reader;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerProducer producer;

    @PostMapping("/upload")
    public String upload(
            @RequestParam("file") MultipartFile file)
            throws Exception {

        try (
                Reader reader =
                        new InputStreamReader(file.getInputStream())
        ) {

            CSVReader csvReader = new CSVReader(reader);

            String[] row;

            csvReader.readNext(); // skip header

            while ((row = csvReader.readNext()) != null) {

                Customer customer =
                        new Customer(
                                Long.parseLong(row[0]),
                                row[1],
                                row[2],
                                row[3]
                        );

                producer.publish(customer);
            }
        }

        return "CSV uploaded successfully";
    }
}
