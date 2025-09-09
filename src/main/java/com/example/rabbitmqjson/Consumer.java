package com.example.rabbitmqjson;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class Consumer {

    @RabbitListener(queues = "${my.queue}")
    public void listen(Product message) {
        System.out.println("Received " + message.getName()+ " " + message.getPrice());
    }

}
