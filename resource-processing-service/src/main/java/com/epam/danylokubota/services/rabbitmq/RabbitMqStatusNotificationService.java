package com.epam.danylokubota.services.rabbitmq;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.epam.danylokubota.services.StatusNotificationService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class RabbitMqStatusNotificationService implements StatusNotificationService {

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;
    @Value("${app.rabbitmq.processed-queue}")
    private String processedQueueName;


    @Override
    public void notifyResourceProcessed(Long id) {
        System.out.println(String.format("PROCESSED NOTIFICATION %s", processedQueueName));
        rabbitTemplate.convertAndSend(exchangeName, processedQueueName, id);
    }
    
}
