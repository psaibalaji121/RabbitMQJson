package com.example.rabbitmqjson;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class Controller {

    private  final Producer producer;

    public Controller(Producer producer) {
        this.producer = producer;
    }

    @PostMapping
    public String sendMessage(@RequestBody Product message) {
        producer.sendMessage(message);
        return "Message sent";
    }
}
