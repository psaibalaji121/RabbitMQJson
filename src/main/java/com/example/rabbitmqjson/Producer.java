package com.example.rabbitmqjson;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class Producer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${my.exchange}")
    private String exchange;

    @Value("${my.routing.key}")
    private String routingKey;

    public Producer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    void sendMessage(Product message) {
        rabbitTemplate.convertAndSend(exchange,routingKey,message);
    }
}
