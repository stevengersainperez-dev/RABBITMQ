package com.rabbitmq.producer.service;


import com.rabbitmq.producer.config.RabbitMQConfig;
import com.rabbitmq.producer.dto.ProducerDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

// 👉 Servicio que envía mensajes a RabbitMQ
@Service
public class ProducerService {


    private final RabbitTemplate rabbitTemplate;

    public ProducerService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }


    public void sendOrder(ProducerDTO order) {

        // 👉 Envío del mensaje
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.ROUTING_KEY,
                order
        );

        System.out.println("📤 Pedido enviado: " + order.getProduct());
    }




}
