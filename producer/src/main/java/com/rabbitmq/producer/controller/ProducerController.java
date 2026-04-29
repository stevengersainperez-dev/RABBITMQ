package com.rabbitmq.producer.controller;


import com.rabbitmq.producer.dto.ProducerDTO;
import com.rabbitmq.producer.service.ProducerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// 👉 Endpoint para probar envío
@RestController
@RequestMapping("/orders")
public class ProducerController {

    private final ProducerService producer;

    public ProducerController(ProducerService producer) {
        this.producer = producer;
    }


    @PostMapping
    public String sendOrder(@RequestBody ProducerDTO order) {
        producer.sendOrder(order);
        return "Pedido enviado a RabbitMQ 🚀";
    }
}
