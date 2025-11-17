package org.example.consumer;
import org.example.dto.MessageDTO;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void listen(MessageDTO message) {
        System.out.println("---------------------------------");
        System.out.println("Received Message: " + message);
        System.out.println("---------------------------------");
    }
}