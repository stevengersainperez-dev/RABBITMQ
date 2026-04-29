package com.rabbitmq.producer.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor  // Genera constructor vacío
@AllArgsConstructor // Genera constructor con todos los argumentos
public class ProducerDTO {


    private String product;
}
