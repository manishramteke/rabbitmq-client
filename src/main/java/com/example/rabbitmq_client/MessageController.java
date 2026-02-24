package com.example.rabbitmq_client;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final RabbitMQClient rabbitMQClient;

    public MessageController(RabbitMQClient rabbitMQClient) {
        this.rabbitMQClient = rabbitMQClient;
    }

    @PostMapping
    public String send(@RequestBody String message) {
        rabbitMQClient.sendMessage(message);
        return "Message sent successfully!";
    }
}