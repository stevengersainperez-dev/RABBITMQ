package com.rabbitmq.consumer.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

// 👉 Debe ser igual al del producer
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsumerDTO {


    private String product;

}
