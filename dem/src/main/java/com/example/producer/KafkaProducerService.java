package com.example.producer;

import com.example.dto.MessageDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    @Value("${app.kafka.topic}")
    private String topic;

    @Autowired
    private KafkaTemplate<String, MessageDTO> kafkaTemplate;

    public void sendMessage(MessageDTO message) {
        // Gửi message. Key có thể dùng để phân hoạch, ở đây ta dùng user
        kafkaTemplate.send(topic, message.getUser(), message);
        System.out.println("Sent message: " + message);
    }
}