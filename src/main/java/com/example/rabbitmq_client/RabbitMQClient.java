package com.example.rabbitmq_client;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQClient {

    private final RabbitTemplate rabbitTemplate;

    static final String topicExchangeName = "spring-boot-exchange";

    public RabbitMQClient(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessage(String message) {
        rabbitTemplate.convertAndSend(
                topicExchangeName,
                "foo.bar.baz",
                message
        );

        System.out.println("Sent message: " + message);
    }
}