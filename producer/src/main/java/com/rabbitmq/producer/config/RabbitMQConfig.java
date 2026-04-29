package com.rabbitmq.producer.config;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



// 👉 Configuración centralizada de RabbitMQ
@Configuration
public class RabbitMQConfig {


    // 👉 Constantes para evitar errores de escritura
    public static final String QUEUE = "order.queue";
    public static final String EXCHANGE = "order.exchange";
    public static final String ROUTING_KEY = "order.routing";

    // 👉 Exchange: distribuye mensajes
    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(EXCHANGE);
    }

    // 👉 Cola: donde se almacenan los mensajes
    @Bean
    public Queue queue() {
        return new Queue(QUEUE, true); // durable = true
    }

    // 👉 Binding: conecta exchange + cola + routing key
    @Bean
    public Binding binding(Queue queue, DirectExchange exchange) {
        return BindingBuilder
                .bind(queue)
                .to(exchange)
                .with(ROUTING_KEY);
    }


    @Bean
    public MessageConverter jsonConverter() {
        return new Jackson2JsonMessageConverter();
    }






}
