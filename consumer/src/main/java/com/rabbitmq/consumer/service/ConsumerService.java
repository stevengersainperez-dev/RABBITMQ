package com.rabbitmq.consumer.service;

import com.rabbitmq.consumer.config.RabbitMQConfig;
import com.rabbitmq.consumer.dto.ConsumerDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;


// 👉 Listener que consume mensajes automáticamente
@Component
public class ConsumerService {

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receive(ConsumerDTO order) {

        System.out.println("📦 Pedido recibido:");
        System.out.println("Producto: " + order.getProduct());
        System.out.println("✅ Procesado correctamente");
    }
}
