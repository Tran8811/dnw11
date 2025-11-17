package com.example.producer;

import com.example.dto.MessageDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MessageController {

    @Autowired
    private KafkaProducerService producerService;

    @PostMapping("/send")
    public String sendMessage(@RequestBody MessageDTO message) {
        // Gán timestamp thực tế
        message.setTimestamp(System.currentTimeMillis());
        producerService.sendMessage(message);
        return "Message sent successfully!";
    }
}